package mobile.pages;

import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;
import utils.CompanionExcelUtils;
import utils.GestureUtils;
import utils.UserDataStore;

import java.util.Map;

import static utils.WaitUtils.waitForElement;

public class HomePageGuide extends BasePage {
    private final By Greetings = By.xpath("//android.view.View[contains(@content-desc,'Hello')]");
    private final By CreateGroup = By.xpath("//android.widget.ImageView[@content-desc='Home']/following-sibling::android.view.View[1]");
    private final By groupName = By.xpath("//android.view.View[@content-desc='Group Name*']/following-sibling::android.widget.EditText[1]");
    private final By type1 = AppiumBy.accessibilityId("Activity");
    private final By type2 = AppiumBy.accessibilityId("Consult");
    private final By description =By.xpath("//android.view.View[@content-desc='Description']/following-sibling::android.widget.EditText");
   private final By startDate = By.xpath("//android.view.View[@content-desc='Start Date*']/following-sibling::android.view.View[2]");
   private final By endDate = By.xpath("//android.view.View[@content-desc='Start Date*']/following-sibling::android.view.View[4]");
    private final By calendarStartDate   =AppiumBy.accessibilityId("30, Thursday, April 30, 2026, Today");
    private final  By ok = AppiumBy.accessibilityId("OK");
   private final By calendarEndDate   =AppiumBy.accessibilityId("30, Thursday, April 30, 2026");
    private final By dateEntering = AppiumBy.accessibilityId("Switch to input");
    private final By enterDate = By.className("android.widget.EditText");
    private final By createGroupBtn = By.xpath("//android.widget.Button[contains(@content-desc,'Create Group')]");
    private final By successMessage = AppiumBy.accessibilityId("Group created successfully!");
    private  final By Done = AppiumBy.accessibilityId("Done");
    private final By AddMembers = By.xpath("//android.widget.Button[contains(@content-desc,'Add Members')]");
    private final By searchMembers = By.className("android.widget.EditText");
    private final By MatchedResult = By.xpath("(//android.widget.Button[@content-desc=\"Add\"])[1]");
    private final  By continueBtn = AppiumBy.accessibilityId("Continue");
        private final By AddBtn = By.xpath("//android.widget.Button[contains(@content-desc,'members to group')]");
        private final By RequestMsg= By.xpath("//android.view.View[contains(@content-desc,'Request to join')]");


   public boolean GreetingIsDisplayed() {
        return isDisplayed(Greetings);
    }
    public void CreateGroup(){
        waitForElement(CreateGroup);
        click(CreateGroup);
    }
    public void GroupCreationData(){
        waitForElement(groupName) ;
        click(groupName);
        type(groupName,"newGroup");
        click(type2);
        click(description);
        type(description,"health");
        GestureUtils.closeKeyboard();
        click(startDate);
        click(calendarStartDate);
        //type(enterDate,"04/28/2026");
        click(ok);
        click(endDate);
        click(dateEntering);
        click(enterDate);
        driver.findElement(enterDate).clear();
        type(enterDate,"04/30/2026");
        click(ok);
        click(createGroupBtn);
        waitForElement(successMessage);
        click(Done);

    }
    public boolean SuccessMessageIsDisplayed() {
        return isDisplayed(successMessage);
    }
    public void addMembers() throws Exception {
       waitForElement(AddMembers);
       click(AddMembers);
       click(searchMembers);
        Map<String,String> user =
                CompanionExcelUtils.getLatestCreatedUser(
                        "src/test/resources/testdata/users.xlsx"
                );
        String userName = user.get("FirstName")+ " " +user.get("LastName");
        type(searchMembers, userName);
        Thread.sleep(3000);
        //type(searchMembers,"OWQA");
       //waitForElement(MatchedResult);
       click(MatchedResult);
        GestureUtils.closeKeyboard();
        click(continueBtn);
        click(AddBtn);
        click(Done);

    }
    public void validateGuideValue(
            String label,
            String expected) {


        By locator =
                By.xpath("//android.widget.ImageView[contains(@content-desc,'"
                        + label + "')]");

        waitForElement(locator);

        String actual =
                driver.findElement(locator)
                        .getAttribute("content-desc");

        actual = actual.replace(".0","");

        if(!actual.contains(expected)) {

            throw new RuntimeException(
                    label + " mismatch. Expected: "
                            + expected + " Actual: "
                            + actual
            );
        }
    }
    public void validateSharedData() throws Exception {
        click(By.xpath("//android.view.View[contains(@content-desc,'Pending Invites')]"));
        click(By.xpath("//android.view.View[contains(@content-desc,'Members')]"));
        // Click latest member/user
        Map<String,String> user =
                CompanionExcelUtils.getLatestCreatedUser(
                        "src/test/resources/testdata/users.xlsx"
                );

        String userName =
                user.get("FirstName") + " " +
                        user.get("LastName");

        By member =
                By.xpath("//*[contains(@content-desc,'"
                        + userName + "')]");

        waitForElement(member);
        click(member);

        // Validate values
        validateGuideValue(
                "Blood Pressure",
                UserDataStore.bp
        );

        validateGuideValue(
                "Heart Rate",
                UserDataStore.hr
        );

        validateGuideValue(
                "SpO2",
                UserDataStore.spo2
        );

        validateGuideValue(
                "Weight",
                UserDataStore.weight
        );
    }
}

