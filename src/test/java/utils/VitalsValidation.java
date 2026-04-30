package utils;

import org.openqa.selenium.By;
import org.testng.Assert;
import mobile.pages.BasePage;

import static utils.WaitUtils.waitForElement;

public class VitalsValidation extends BasePage {

    public By card(String label) {
        return By.xpath(
                "//android.widget.ImageView[contains(@content-desc,'" + label + "')]"
        );
    }

    public void validateIfPresentByLabel(
            String label,
            String expected,
            String fieldName) {

        if (expected != null && !expected.trim().isEmpty()) {

            By locator = card(label);

            waitForElement(locator);

            String actual =
                    driver.findElement(locator)
                            .getAttribute("content-desc");

            Assert.assertTrue(
                    actual.contains(expected),
                    fieldName + " mismatch. Expected: "
                            + expected + " Actual: " + actual
            );
        }
    }
}