package com.wipro.poc.tests;

import com.wipro.poc.base.BaseTest;
import com.wipro.poc.pages.HomePage;
import com.wipro.poc.pages.RegisterPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class RegisterPageTest extends BaseTest {

    @Test(description = "TC05 - 'Get FreeCRM' opens the sign-up form (form is NOT submitted)")
    public void verifyRegisterPageElements() {
        RegisterPage reg = new HomePage(driver).open(baseUrl).goToRegister();

        Assert.assertTrue(reg.isLoaded(), "Register URL not reached: " + reg.getCurrentUrl());
        Assert.assertTrue(reg.isFormVisible(), "Sign-up form not visible");
        Assert.assertTrue(reg.inputCount() > 0, "Sign-up form has no input fields");
        Assert.assertTrue(reg.isSubmitVisible(), "Sign-up button not visible");
    }
}
