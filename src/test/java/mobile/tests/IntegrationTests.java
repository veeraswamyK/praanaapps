package mobile.tests;

import io.appium.java_client.android.AndroidDriver;
import mobile.base.MobileBaseTest;
import mobile.pages.HomePageCompanion;
import mobile.pages.HomePageGuide;
import mobile.pages.OnboardingPages;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import java.time.Duration;

import static utils.WaitUtils.waitForElement;
import static core.DriverManager.getDriver;

@Listeners(listeners.ExtentReportListener.class)
public class IntegrationTests extends MobileBaseTest {

    // ---------------- GUIDE LOCATORS ----------------
    private final By guideLoginScreen =
            By.xpath("//android.widget.ImageView[contains(@content-desc,'Mobile OTP')]");
    private final By guideCameraScreen =
            By.xpath("//android.widget.TextView[@text='Move face in front of camera']");
    private final By guideDashboard =
            By.xpath("//android.widget.TextView[@text='Dashboard']");
    private final By groupName = By.xpath("//android.view.View[@content-desc='Group Name*']/following-sibling::android.widget.EditText[1]");


    private final By guideGroups =
            By.xpath("//android.widget.TextView[@text='Groups']");

    // ---------------- COMPANION LOCATORS ----------------
    private final By companionCameraScreen =
            By.xpath("//android.widget.TextView[@text='Move face in front of camera']");

    private final By companionHome =
            By.xpath("//android.view.View[contains(@content-desc,'Hello')]");

    // ---------------- COMMON ----------------
    private final By allowButton =
            By.xpath("//android.widget.Button[@text='Allow']");

    @Test(groups = {"regression", "integration"})
    public void CreatingGroup() throws Exception {

        OnboardingPages onboarding = new OnboardingPages();
        HomePageCompanion companion = new HomePageCompanion();
        HomePageGuide guide = new HomePageGuide();

        // STEP 1 - Companion Ready
        switchToCompanionAndStabilize();

        // STEP 2 - Guide App
        companion.switchToGuideApp();
        switchToGuideAndStabilize();

        // Login only if needed
        if (isDisplayed(guideCameraScreen, 3)) {
            onboarding.GuideLogin();
            guide.CreateGroup();

        }

        // Create Group


        // STEP 3 - Companion App
        guide.switchToCompanionApp();
        switchToCompanionAndStabilize();

        // Login only if needed
        onboarding.companionAppLogin();

        // Enter vitals
        companion.LogVitalDataManually();
        companion.captureDisplayedVitals();

        // STEP 4 - Guide App
        companion.switchToGuideApp();
        switchToGuideAndStabilize();

        guide.GroupCreationData();
        guide.addMembers();

        // STEP 5 - Companion App
        guide.switchToCompanionApp();
        switchToCompanionAndStabilize();

        companion.acceptRequest();

        Assert.assertTrue(
                companion.IsSuccessMessageDisplayed(),
                "Success message should display"
        );

        // STEP 6 - Final Validation in Guide
        companion.switchToGuideApp();
        switchToGuideAndStabilize();

        guide.validateSharedData();
    }

    // =====================================================
    // GUIDE STATE HANDLER
    // =====================================================
    private void switchToGuideAndStabilize() {

        handlePermissionPopup();

        waitUntilAnyVisible(
                guideCameraScreen,
                groupName,
                guideLoginScreen,
                guideDashboard,
                guideGroups

        );
    }

    // =====================================================
    // COMPANION STATE HANDLER
    // =====================================================
    private void switchToCompanionAndStabilize() {

        handlePermissionPopup();

        waitUntilAnyVisible(
                companionCameraScreen,
                companionHome
        );
    }

    // =====================================================
    // HANDLE PERMISSION POPUPS
    // =====================================================
    private void handlePermissionPopup() {

        if (isDisplayed(allowButton, 2)) {
            getDriver().findElement(allowButton).click();
        }
    }

    // =====================================================
    // WAIT FOR ANY VALID SCREEN
    // =====================================================
    private void waitUntilAnyVisible(By... locators) {

        long end = System.currentTimeMillis() + Duration.ofSeconds(25).toMillis();

        while (System.currentTimeMillis() < end) {

            for (By locator : locators) {
                if (isDisplayed(locator, 1)) {
                    return;
                }
            }

            sleep(1000);
        }

        throw new RuntimeException("No expected screen appeared.");
    }

    // =====================================================
    // SAFE DISPLAY CHECK
    // =====================================================
    private boolean isDisplayed(By locator, int seconds) {

        try {
            long end = System.currentTimeMillis() + Duration.ofSeconds(seconds).toMillis();

            while (System.currentTimeMillis() < end) {
                if (getDriver().findElements(locator).size() > 0 &&
                        getDriver().findElement(locator).isDisplayed()) {
                    return true;
                }
                sleep(500);
            }

        } catch (Exception ignored) {
        }

        return false;
    }

    // =====================================================
    // SAFE SLEEP
    // =====================================================
    private void sleep(long millis) {

        try {
            Thread.sleep(millis);
        } catch (InterruptedException ignored) {
        }
    }
}