package com.wipro.poc.tests;

import com.wipro.poc.base.BaseTest;
import com.wipro.poc.pages.HomePage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class HomePageTest extends BaseTest {

    @Test(description = "TC01 - Home page loads with correct title, hero text and call-to-action buttons")
    public void verifyHomePageLoads() {
        HomePage home = new HomePage(driver).open(baseUrl);

        Assert.assertTrue(home.getTitle().contains("FreeCRM"), "Title should contain FreeCRM: " + home.getTitle());
        Assert.assertTrue(home.heroText().toLowerCase().contains("free crm"), "Hero heading mismatch: " + home.heroText());
        Assert.assertTrue(home.isLogInVisible(), "'Log in' link not visible");
        Assert.assertTrue(home.isGetFreeCrmVisible(), "'Get FreeCRM' button not visible");
        Assert.assertTrue(home.isStartFreeVisible(), "'Start free' button not visible");
    }
}
