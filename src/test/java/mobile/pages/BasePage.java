package mobile.pages;

import core.DriverManager;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

public class BasePage {

    protected AppiumDriver driver = DriverManager.getDriver();

    protected WebElement find(By locator)               { return driver.findElement(locator); }
    protected void click(By locator)                    { find(locator).click(); }
    protected void type(By locator, String text)        { find(locator).sendKeys(text); }
    protected String getText(By locator)                { return find(locator).getText(); }
    public void clickByPartialText(String text) {
        By locator = AppiumBy.xpath(
                "//android.view.View[contains(@content-desc,'" + text + "')]"
        );
        click(locator);
    }

    protected boolean isTargetPageLoaded(By locator) {
        try {
            return DriverManager.getDriver().findElement(locator).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    protected boolean isDisplayed(By locator) {
        try {
            return driver.findElement(locator).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    public void switchToGuideApp() {

        ((AndroidDriver) driver)
                .activateApp("com.aarogyatech.praanaGuide");

        try {
            Thread.sleep(5000);   // wait 5 seconds
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public void switchToCompanionApp() {

        ((AndroidDriver) driver)
                .activateApp("com.aarogyatech.praanaCompanion");

        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

}
