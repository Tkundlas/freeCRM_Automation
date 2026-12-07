package com.wipro.poc.tests;

import com.wipro.poc.base.BaseTest;
import com.wipro.poc.pages.HomePage;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class NavigationTest extends BaseTest {

    @DataProvider(name = "navItems")
    public Object[][] navItems() {
        return new Object[][] {
            {"Features", "/features"},
            {"Pricing", "/pricing"},
            {"Integrations", "/integrations"},
            {"Industries", "/industries"}
        };
    }

    @Test(dataProvider = "navItems", description = "TC02 - Main navigation opens the correct page")
    public void verifyMainNavigation(String menu, String expectedPath) {
        HomePage home = new HomePage(driver).open(baseUrl);
        home.clickNav(menu);
        Assert.assertTrue(home.waitForUrlContains(expectedPath),
                menu + " should navigate to " + expectedPath + " but was " + home.getCurrentUrl());
    }
}
