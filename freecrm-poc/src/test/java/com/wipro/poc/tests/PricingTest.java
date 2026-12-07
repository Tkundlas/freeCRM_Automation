package com.wipro.poc.tests;

import com.wipro.poc.base.BaseTest;
import com.wipro.poc.pages.HomePage;
import com.wipro.poc.pages.PricingPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class PricingTest extends BaseTest {

    @Test(description = "TC03 - Pricing page lists Free, Pro and Enterprise plans with prices")
    public void verifyPricingPlans() {
        HomePage home = new HomePage(driver).open(baseUrl);
        home.clickNav("Pricing");
        Assert.assertTrue(home.waitForUrlContains("/pricing"), "Pricing page did not open");

        PricingPage pricing = new PricingPage(driver);
        for (String plan : new String[] {"Free", "Pro", "Enterprise"}) {
            Assert.assertTrue(pricing.planIsListed(plan), "Plan not listed: " + plan);
        }
        for (String price : new String[] {"$0", "$10", "$25"}) {
            Assert.assertTrue(pricing.pageShowsPrice(price), "Price not shown: " + price);
        }
    }
}
