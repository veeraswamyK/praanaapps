package mobile.tests;

import mobile.base.MobileBaseTest;
import mobile.pages.HomePageCompanion;
import mobile.pages.OnboardingPages;
import org.testng.Assert;
import org.testng.annotations.Test;
import utils.ExcelUtils;
import utils.VitalsValidation;

import java.util.Map;
import org.testng.annotations.Listeners;

@Listeners(listeners.ExtentReportListener.class)
public class CompanionAppTest extends MobileBaseTest{
    @Test(groups = {"regression","login"})
    public void SignUpCompanion() throws Exception {
        OnboardingPages onboardingPages = new OnboardingPages();
        onboardingPages.closeFacialRecognization();
        Assert.assertTrue(onboardingPages.loginDisplayed(), "Login page should display");
        onboardingPages.tapLogin();
        onboardingPages.SignUpNumber();
        Assert.assertTrue(onboardingPages.acceptPermissionsIsDisplayed(), "for new number consent should display");
        onboardingPages.enterOTP();
        onboardingPages.verifyOTP();
        Assert.assertTrue(onboardingPages.SignUpIsDisplayed(), "SignUp page should display");
        onboardingPages.SignUpUserDetails();
    }

    @Test(groups = {"regression","login"},dependsOnMethods = "SignUpCompanion")
    public void testValidLogin() throws Exception {
        OnboardingPages onboardingPages=new OnboardingPages();
        onboardingPages.closeFacialRecognization();
        Assert.assertTrue(onboardingPages.loginDisplayed(), "Login page should display");
        onboardingPages.tapLogin();
        Assert.assertTrue(onboardingPages.numberfieldDisplayed(),"Mobile number should display");
        onboardingPages.enterMobileNumber();
        onboardingPages.enterOTP();
        onboardingPages.verifyOTP();
        HomePageCompanion hopePageCompanion=new HomePageCompanion();
        Assert.assertTrue(hopePageCompanion.GreetingIsDisplayed(),"login failed");

    }
    @Test(groups = {"regression","login"},dependsOnMethods = "SignUpCompanion")
    public void testInValidLogin() throws Exception {
        OnboardingPages onboardingPages=new OnboardingPages();
        onboardingPages.closeFacialRecognization();
        Assert.assertTrue(onboardingPages.loginDisplayed(), "Login page should display");
        onboardingPages.tapLogin();
        Assert.assertTrue(onboardingPages.numberfieldDisplayed(),"Mobile number should display");
        onboardingPages.enterMobileNumber();
        onboardingPages.InvalidOTP();
        onboardingPages.verifyOTP();
        HomePageCompanion hopePageCompanion=new HomePageCompanion();
        Assert.assertTrue(hopePageCompanion.IncorrectIsDisplayed(),"login failed");

    }

    @Test(groups = {"regression"},dependsOnMethods = "testValidLogin")
    public void DataEntryPositive()
            throws Exception {
        OnboardingPages onboardingPages=new OnboardingPages();
        onboardingPages.companionLogin();

        String file =
                System.getProperty(
                        "excelPath"
                );

        Map<String,String> data =
                ExcelUtils.getRowData(
                        file,
                        "Positive"
                );


        HomePageCompanion hopePageCompanion =
                new HomePageCompanion();

        hopePageCompanion.LogDataManually();

        hopePageCompanion.EnterSystolic(data.get("Systolic"));


        hopePageCompanion.EnterDiastolic(data.get("Diastolic"));

        hopePageCompanion.EnterHeartRate(data.get("HeartRate"));

        hopePageCompanion.EnterBloodOxygen(data.get("BloodOxygen"));

        hopePageCompanion.EnterWeight(data.get("Weight"));

        hopePageCompanion.EnterTemperature(data.get("Temperature"));

        hopePageCompanion.EnterBloodGlucose(data.get("BloodGlucose"));

        hopePageCompanion.EnterSugarLevel();
        VitalsValidation validation = new VitalsValidation();

//        validation.validateIfPresentByLabel(
//                "SPO2",
//                data.get("BloodOxygen"),
//                "SPO2"
//        );

        validation.validateIfPresentByLabel(
                "HR",
                data.get("HeartRate"),
                "Heart Rate"
        );

        validation.validateIfPresentByLabel(
                "Weight",
                data.get("Weight"),
                "Weight"
        );

        validation.validateIfPresentByLabel(
                "Glucose",
                data.get("BloodGlucose"),
                "Glucose"
        );

        validation.validateIfPresentByLabel(
                "BP",
                data.get("Systolic") + "/" + data.get("Diastolic"),
                "Blood Pressure"
        );
    }
}


