package mobile.pages;

import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;
import org.testng.Assert;
import utils.ExcelUtils;
import utils.GestureUtils;
import utils.LoggerUtil;
import utils.UserDataStore;

import java.util.Map;

import static utils.WaitUtils.waitForElement;

public class HomePageCompanion extends BasePage{
    private  final By Greetings = By.xpath("//android.view.View[contains(@content-desc,'Hello')]");
    private final By LogData = By.xpath("//android.widget.ImageView[contains(@content-desc,'Log data')]");
    private final By Systolic = AppiumBy.androidUIAutomator("new UiSelector().className(\"android.widget.EditText\").instance(0)");
    private final By diastolic = AppiumBy.androidUIAutomator("new UiSelector().className(\"android.widget.EditText\").instance(1)");
    private final By HeartRate = By.xpath("//*[contains(@hint,'bpm')]");
    private final By BloodOxygen = By.xpath("//*[@hint='-- %']");
    private final By weight = By.xpath("//*[@hint='-- kg']");
    private final By Temperature = By.xpath("//*[@hint='-- °F']");
    private final By BloodGlucose = By.xpath("//*[@hint='-- mg/dL']");
    private final By bsLevel = AppiumBy.accessibilityId("Before meal");
    private final By save = AppiumBy.accessibilityId("Save");
    private final By dashboardSystolic = AppiumBy.accessibilityId("120");
    private final By dashboardDiastolic = AppiumBy.accessibilityId("80");
    private final By dashboardHeartRate = AppiumBy.accessibilityId("72");
    private final  By LatestMeasurements = AppiumBy.accessibilityId("Latest Measurements");
    private final By healthOrg=By.xpath("//android.view.View[contains(@content-desc,'Health groups')]");
    private final By Accept = AppiumBy.accessibilityId("Accept");
    private final By AcceptVerify = AppiumBy.accessibilityId("Accepted the joining request");
    private final By leave = AppiumBy.accessibilityId("Leave Group");
    private final By leaveBtn = AppiumBy.accessibilityId("Leave");
    private final By cancelBtn = AppiumBy.accessibilityId("Cancel");
    private final By leftSuccessMsg= AppiumBy.accessibilityId("Group left successfully");
    private final By wrongOtp = By.xpath("//android.view.View[contains(@content-desc,'The OTP you entered is incorrect')]");
    private final By temperatureError = By.xpath("//android.view.View[contains(@content-desc,'Temperature should be')]");
    private final By dataLoggedSuccess = AppiumBy.accessibilityId("Data logged successfully");

    public boolean GreetingIsDisplayed() {

        return isDisplayed(Greetings);
    }
    public boolean IncorrectIsDisplayed(){
        return isDisplayed(wrongOtp);
    }
    public void LogDataManually(){
        waitForElement(LogData);
        click(LogData);
    }

    public void EnterSystolic(String val){
        click(Systolic);
        type(Systolic,val);
    }
    public void EnterDiastolic(String val){
        click(diastolic);
        type(diastolic,val);
    }
    public void EnterHeartRate(String val){
          waitForElement(HeartRate);
        click(HeartRate);
        type(HeartRate,val);
        GestureUtils.closeKeyboard();
    }

    public void EnterBloodOxygen(String val){
            waitForElement(BloodOxygen);
        click(BloodOxygen);
        type(BloodOxygen,val);
        GestureUtils.closeKeyboard();
    }

    public void EnterWeight(String val){
        waitForElement(weight);
        click(weight);
        type(weight,val);
        GestureUtils.closeKeyboard();
    }

    public void EnterTemperature(String val){


        waitForElement(Temperature);
        click(Temperature);
        type(Temperature,val);
        GestureUtils.closeKeyboard();
        if(isDisplayed(temperatureError)){
            click(Temperature);
            type(Temperature,"36.5");
            GestureUtils.closeKeyboard();
        }
    }

    public void EnterBloodGlucose(String val){
        waitForElement(BloodGlucose);
        click(BloodGlucose);
        type(BloodGlucose,val);
        GestureUtils.closeKeyboard();
    }
    public boolean IsDataSuccessIsDisplayed(){
        return isDisplayed(dataLoggedSuccess);
    }
 public void EnterSugarLevel()
 {
     click(bsLevel);
     click(save);
     waitForElement(Greetings);
//     driver.navigate().back();
     waitForElement(LatestMeasurements);
     click(By.xpath("//android.widget.ImageView[contains(@content-desc,'Social')]"));
     click(By.xpath("//android.widget.ImageView[contains(@content-desc,'Home')]"));
     Assert.assertTrue(
             IsDataSuccessIsDisplayed(),
             "Success message should display");
 }
    public String getDisplayedSystolic() {
        return getText(dashboardSystolic);
    }

    public String getDisplayedDiastolic() {
        return getText(dashboardDiastolic);
    }
public void acceptRequest(){
        click(healthOrg);
        click(Accept);

    }
    public boolean IsSuccessMessageDisplayed(){
        return isDisplayed(AcceptVerify);
    }
    public void LogVitalDataManually() throws Exception {
        String file =
                System.getProperty(
                        "excelPath"
                );

        Map<String,String> data =
                ExcelUtils.getRowData(
                        file,
                        "Positive"
                );
        LogDataManually();
        EnterSystolic(data.get("Systolic"));


       EnterDiastolic(data.get("Diastolic"));

        EnterHeartRate(data.get("HeartRate"));

        EnterBloodOxygen(data.get("BloodOxygen"));

        EnterWeight(data.get("Weight"));

        EnterTemperature(data.get("Temperature"));


        EnterBloodGlucose(data.get("BloodGlucose"));

        EnterSugarLevel();

    }
    public String getVitalIfPresent(
            String label) {

        try {

            By locator = By.xpath(
                    "//android.widget.ImageView[contains(@content-desc,'"
                            + label + "')]"
            );

            if (isDisplayed(locator)) {

                String fullText =
                        driver.findElement(locator)
                                .getAttribute("content-desc");

                String[] lines =
                        fullText.split("\\n");

                if(lines.length >= 2) {
                    return lines[1].trim();
                }

                return fullText.trim();
            }

        } catch (Exception e) {
        }

        return "";
    }
    public void captureDisplayedVitals() {

        UserDataStore.bp =
                getVitalIfPresent("BP");


        UserDataStore.hr =
                getVitalIfPresent("HR");

        UserDataStore.spo2 =
                getVitalIfPresent("SPO2");

        UserDataStore.weight =
                getVitalIfPresent("Weight");

        UserDataStore.glucose =
                getVitalIfPresent("Glucose");

        LoggerUtil.info(
                "Companion Captured Values"
        );

        LoggerUtil.info(
                "BP : " + UserDataStore.bp
        );

        LoggerUtil.info(
                "HR : " + UserDataStore.hr
        );

        LoggerUtil.info(
                "SPO2 : " + UserDataStore.spo2
        );

        LoggerUtil.info(
                "Weight : " + UserDataStore.weight
        );
    }
}
