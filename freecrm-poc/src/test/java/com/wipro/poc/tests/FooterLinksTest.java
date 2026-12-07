package com.wipro.poc.tests;

import com.wipro.poc.base.BaseTest;
import com.wipro.poc.config.ConfigReader;
import com.wipro.poc.pages.HomePage;
import com.wipro.poc.utils.LinkChecker;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class FooterLinksTest extends BaseTest {

    private static final String[] LINKS = {"Privacy", "Terms", "About", "Contact", "Help center", "Docs"};

    @Test(description = "TC06 - Footer / legal links return a healthy HTTP status (throttled, one request each)")
    public void verifyFooterLinks() throws Exception {
        new HomePage(driver).open(baseUrl);
        long delay = ConfigReader.getInt("link.check.delay.ms");
        StringBuilder broken = new StringBuilder();

        for (String text : LINKS) {
            List<WebElement> found = driver.findElements(By.linkText(text));
            Assert.assertFalse(found.isEmpty(), "Link not found on page: " + text);
            String href = found.get(0).getAttribute("href");
            int status = LinkChecker.statusOf(href);
            if (status >= 400) broken.append(text).append(" -> ").append(href).append(" [").append(status).append("]\n");
            Thread.sleep(delay); // deliberate throttle for a live site (not a UI wait)
        }
        Assert.assertTrue(broken.length() == 0, "Broken links:\n" + broken);
    }
}
