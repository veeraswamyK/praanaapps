package mobile.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import org.openqa.selenium.By;
import utils.CompanionExcelUtils;
import utils.RandomDataGenerator;
import utils.UserDataStore;

import java.util.Map;

import static utils.GestureUtils.*;
import static utils.RandomDataGenerator.generateRandomMobile;
import static utils.RandomDataGenerator.generateRandomName;
import static utils.WaitUtils.waitForElement;

public class OnboardingPages extends BasePage{
    private final By closeBtn = By.xpath("android.widget.Button");
    private final By loginBtn = AppiumBy.accessibilityId("Login");
    private final By loginBtnFallback = By.xpath("//android.widget.ImageView[contains(@content-desc,'Mobile OTP')]");
    private final By IAmNewHere = AppiumBy.accessibilityId("I am new here");
    private final By MobileNumber = By.xpath("//android.widget.EditText");
    private final By countryCode = AppiumBy.accessibilityId("+1");
    private final By countryCode1 = AppiumBy.accessibilityId("(+91)");
    private final By welcome = AppiumBy.accessibilityId("Welcome to Praana");
    private final By startJourney = AppiumBy.accessibilityId("Use your mobile number to start journey");
    private final By indiacode = By.xpath("//android.widget.ImageView[contains(@content-desc,'India')]");
    private final By next= AppiumBy.accessibilityId("Next");
    private final By otp = By.xpath("//android.widget.EditText");
    private final By verify = AppiumBy.accessibilityId("Verify");
    private final By verifyphoneNumber = AppiumBy.accessibilityId("Verify phone number");
    private  final  By resend = AppiumBy.accessibilityId("Resend OTP");
    private final By sendOtp = AppiumBy.accessibilityId("Send OTP");
    private final By agree = AppiumBy.accessibilityId("I agree to receive one-time verification codes via SMS to this number");
    private final By consent = AppiumBy.accessibilityId("I consent to share the data with Praana to give personalised experience");
    private final By Signup = AppiumBy.accessibilityId("Sign up");
    private final By firstName = AppiumBy.androidUIAutomator("new UiSelector().className(\"android.widget.EditText\").instance(0)");
    private final By lastName = AppiumBy.androidUIAutomator("new UiSelector().className(\"android.widget.EditText\").instance(1)");
    private final By calendar = AppiumBy.androidUIAutomator("new UiSelector().className(\"android.widget.ImageView\").instance(3)");
    private final By Gender = By.xpath("//android.widget.ImageView[contains(@content-desc,'Gender')]");
    private final By confirm = AppiumBy.accessibilityId("Confirm");
    private final By selectDate = AppiumBy.accessibilityId("1, Wednesday, April 1, 2026");
    private final By ok = AppiumBy.accessibilityId("OK");
    private final By male = AppiumBy.accessibilityId("Male");
    private final By newElement = By.xpath("//android.widget.TextView[@text=\"Move face in front of camera\"]");

    public void closeFacialRecognization() {
        waitForElement(newElement);
        driver.navigate().back();

    }
    public boolean loginDisplayed(){
        waitForElement(welcome);
        return isTargetPageLoaded(welcome);
    }
    public boolean SignUpIsDisplayed(){
        return isTargetPageLoaded(Signup);
    }
    public boolean acceptPermissionsIsDisplayed(){
        return isTargetPageLoaded(agree)&&isTargetPageLoaded(consent);
    }
    public void tapLogin() {
        waitForElement(loginBtn);
        if (isDisplayed(loginBtn)) {
            click(loginBtn);
        } else {
            click(loginBtnFallback);
        }
    }
    public boolean numberfieldDisplayed(){
        return isTargetPageLoaded(welcome);
    }
    public void SignUpNumber(){
        if (isDisplayed(countryCode)) {
            click(countryCode);
            click(indiacode);
            waitForElement(MobileNumber);
            click(MobileNumber);
            String mobile =
                    RandomDataGenerator.generateRandomMobile();
            UserDataStore.mobile = mobile;
            type(MobileNumber, mobile);
            click(next);
            click(agree);
            click(consent);
        }
    }
    public void SignUpUserDetails() throws Exception {
        if (isDisplayed(Signup)) {
            click(firstName);
            String first = RandomDataGenerator.generateFirstName();
            UserDataStore.firstName = first;
            type(firstName,first);
            click(lastName);
            String last =
                    RandomDataGenerator.generateRandomName();
            UserDataStore.lastName = last;
            type(lastName, last);
            click(calendar);
            click(selectDate);
            click(ok);
            click(Gender);
            click(male);
            waitForElement(confirm);
            click(confirm);

            CompanionExcelUtils.saveUser(
                    "src/test/resources/testdata/users.xlsx",
                    UserDataStore.mobile,
                    UserDataStore.firstName,
                    UserDataStore.lastName,
                    "Active"
            );
        }
    }

    public void enterMobileNumber() throws Exception {
        if (isDisplayed(countryCode)) {
            click(countryCode);
            click(indiacode);
            click(MobileNumber);
            Map<String,String> user =
                    CompanionExcelUtils.getLatestCreatedUser(
                            "src/test/resources/testdata/users.xlsx"
                    );

            type(MobileNumber,
                    user.get("Mobile"));
            //type(MobileNumber, UserDataStore.mobile);
            click(next);
        } else {
            click(countryCode1);
            ContainerScroll(indiacode);
            click(indiacode);
            click(MobileNumber);
            type(MobileNumber,"6303107361");
            click(sendOtp);
        }

    }
    public void enterOTP(){
        if(isDisplayed(resend)) {
            waitForElement(resend);
            click(otp);
            type(otp, "0000");
        } else if (isDisplayed(resend)) {
            click(otp);
            type(otp, "0000");
        }
    }
    public void InvalidOTP(){
        if(isDisplayed(resend)) {
            waitForElement(resend);
            click(otp);
            type(otp, "1111");
        } else if (isDisplayed(resend)) {
            click(otp);
            type(otp, "1111");
        }
    }
    public void verifyOTP(){
        click(verify);
    }
    public void companionLogin() throws Exception {
        waitForElement(newElement);
        driver.navigate().back();
        click(loginBtn);
        click(countryCode);
        click(indiacode);
        click(MobileNumber);
        Map<String,String> user =
                CompanionExcelUtils.getLatestCreatedUser(
                        "src/test/resources/testdata/users.xlsx"
                );

        type(MobileNumber,
                user.get("Mobile"));
        //type(MobileNumber,"9441474328");
        click(next);
        waitForElement(resend);
        click(otp);
        type(otp, "0000");
        click(verify);
    }
    public void companionAppLogin() throws Exception {
        waitForElement(newElement);
        driver.navigate().back();
        click(loginBtn);
        click(countryCode);
        click(indiacode);
        click(MobileNumber);
        Map<String,String> user =
                CompanionExcelUtils.getLatestCreatedUser(
                        "src/test/resources/testdata/users.xlsx"
                );

        type(MobileNumber,
                user.get("Mobile"));
        //type(MobileNumber,"9441474328");
        click(next);
        waitForElement(resend);
        click(otp);
        type(otp, "0000");
        click(verify);
    }
    public void GuideLogin(){
        waitForElement(newElement);
        driver.navigate().back();
        click(loginBtnFallback);
        click(countryCode1);
        ContainerScroll(indiacode);
        click(indiacode);
        click(MobileNumber);
        type(MobileNumber,"6303107361");
        click(sendOtp);
        waitForElement(resend);
        click(otp);
        type(otp, "0000");
        click(verify);
    }
    public void userRegistration(){

    }

}
