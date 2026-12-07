package com.wipro.poc.base;

import com.wipro.poc.config.ConfigReader;
import java.time.Duration;
import java.util.HashSet;
import java.util.Set;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/** Common, explicit-wait based actions. No Thread.sleep anywhere. */
public abstract class BasePage {
    protected final WebDriver driver;
    protected final WebDriverWait wait;

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getInt("explicit.wait.seconds")));
    }

    protected WebElement visible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected void click(By locator) {
        WebElement el = wait.until(ExpectedConditions.elementToBeClickable(locator));
        try {
            el.click();
        } catch (Exception e) { // fallback if a sticky header overlaps the element
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", el);
        }
    }

    /**
     * Clicks a link that may either navigate in the same tab or open a new tab.
     * If a new tab opens, the driver switches to it.
     */
    protected void clickAndFollow(By locator) {
        String startUrl = driver.getCurrentUrl();
        Set<String> before = new HashSet<>(driver.getWindowHandles());

        click(locator);

        wait.until(d -> d.getWindowHandles().size() > before.size()
                || !d.getCurrentUrl().equals(startUrl));

        Set<String> after = new HashSet<>(driver.getWindowHandles());
        after.removeAll(before);
        if (!after.isEmpty()) {
            driver.switchTo().window(after.iterator().next());
        }
    }

    protected String text(By locator) {
        return visible(locator).getText().trim();
    }

    public boolean isDisplayed(By locator) {
        try {
            return visible(locator).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean waitForUrlContains(String fragment) {
        try {
            return wait.until(ExpectedConditions.urlContains(fragment));
        } catch (Exception e) {
            return false;
        }
    }

    public String getTitle() {
        return driver.getTitle();
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public String bodyText() {
        return visible(By.tagName("body")).getText();
    }
}