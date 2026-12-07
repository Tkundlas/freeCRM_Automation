package com.wipro.poc.pages;

import com.wipro.poc.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {
    private final By heroHeading = By.tagName("h1");
    private final By logInLink = By.linkText("Log in");
    private final By getFreeCrmLink = By.linkText("Get FreeCRM");
    private final By startFreeButton = By.partialLinkText("Start free");

    public HomePage(WebDriver driver) { super(driver); }

    public HomePage open(String baseUrl) {
        driver.get(baseUrl);
        visible(heroHeading);
        return this;
    }

    public String heroText() { return text(heroHeading); }

    public boolean isLogInVisible() { return isDisplayed(logInLink); }
    public boolean isGetFreeCrmVisible() { return isDisplayed(getFreeCrmLink); }
    public boolean isStartFreeVisible() { return isDisplayed(startFreeButton); }

    /** Top-nav item by its visible text: Features, Pricing, Integrations, Industries. */
    public void clickNav(String name) { click(By.linkText(name)); }

    public LoginPage goToLogin() {
        clickAndFollow(logInLink);
        return new LoginPage(driver);
    }

    public RegisterPage goToRegister() {
        clickAndFollow(getFreeCrmLink);
        return new RegisterPage(driver);
    }
}