package com.wipro.poc.pages;

import com.wipro.poc.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/** Read-only: this PoC checks the login form is present but NEVER submits credentials. */
public class LoginPage extends BasePage {
    // Verify these against the live DOM with DevTools (F12) and adjust if needed
    private final By emailField = By.cssSelector("input[type='email'], input[name='email'], input[type='text']");
    private final By passwordField = By.cssSelector("input[type='password']");
    private final By submitButton = By.cssSelector("button[type='submit']");

    public LoginPage(WebDriver driver) { super(driver); }

    public boolean isLoaded() { return waitForUrlContains("/login"); }
    public boolean isEmailFieldVisible() { return isDisplayed(emailField); }
    public boolean isPasswordFieldVisible() { return isDisplayed(passwordField); }
    public boolean isSubmitVisible() { return isDisplayed(submitButton); }
}
