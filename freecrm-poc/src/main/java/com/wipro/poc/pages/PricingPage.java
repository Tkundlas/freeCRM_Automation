package com.wipro.poc.pages;

import com.wipro.poc.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PricingPage extends BasePage {
    public PricingPage(WebDriver driver) { super(driver); }

    /** Plan cards render the plan name as a heading (Free / Pro / Enterprise). */
    public boolean planIsListed(String planName) {
        By plan = By.xpath("//*[self::h1 or self::h2 or self::h3 or self::h4]"
                + "[normalize-space()='" + planName + "']");
        return isDisplayed(plan);
    }

    /** Price check on the page text, e.g. "$10". Tolerant of how the price is split across tags. */
    public boolean pageShowsPrice(String price) {
        return bodyText().contains(price);
    }
}
