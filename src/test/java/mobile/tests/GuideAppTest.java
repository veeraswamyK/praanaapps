package mobile.tests;

import mobile.base.MobileBaseTest;
import mobile.pages.HomePageGuide;
import mobile.pages.HomePageCompanion;
import mobile.pages.OnboardingPages;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.annotations.Listeners;

@Listeners(listeners.ExtentReportListener.class)
public class GuideAppTest  extends MobileBaseTest {

    @Test(groups = {"regression"})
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

        @Test(groups = {"regression"})
        public void testGroupCreation() throws Exception {
            OnboardingPages onboardingPages=new OnboardingPages();
            onboardingPages.GuideLogin();
            HomePageGuide homePageGuide = new HomePageGuide();
            //Assert.assertTrue(homePageGuide.GreetingIsDisplayed(),"login failed");
            homePageGuide.CreateGroup();
            homePageGuide.GroupCreationData();
            homePageGuide.addMembers();

}
}
