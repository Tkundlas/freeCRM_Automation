package com.wipro.poc.tests;

import com.wipro.poc.base.BaseTest;
import com.wipro.poc.pages.HomePage;
import com.wipro.poc.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginPageTest extends BaseTest {

    @Test(description = "TC04 - 'Log in' opens the login page with email, password and submit (no login attempted)")
    public void verifyLoginPageElements() {
        LoginPage login = new HomePage(driver).open(baseUrl).goToLogin();

        Assert.assertTrue(login.isLoaded(), "Login URL not reached: " + login.getCurrentUrl());
        Assert.assertTrue(login.isEmailFieldVisible(), "Email field not visible");
        Assert.assertTrue(login.isPasswordFieldVisible(), "Password field not visible");
        Assert.assertTrue(login.isSubmitVisible(), "Submit button not visible");
    }
}
