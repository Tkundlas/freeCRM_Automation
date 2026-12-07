package com.wipro.poc.pages;

import com.wipro.poc.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/** Read-only: confirms the sign-up form renders. It is NEVER submitted (no real accounts created). */
public class RegisterPage extends BasePage {
    private final By anyInput = By.cssSelector("form input");
    private final By submitButton = By.cssSelector("form button[type='submit'], form button");

    public RegisterPage(WebDriver driver) { super(driver); }

    public boolean isLoaded() { return waitForUrlContains("/register"); }
    public boolean isFormVisible() { return isDisplayed(anyInput); }
    public boolean isSubmitVisible() { return isDisplayed(submitButton); }
    public int inputCount() { return driver.findElements(anyInput).size(); }
}
