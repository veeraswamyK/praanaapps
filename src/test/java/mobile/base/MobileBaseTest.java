package mobile.base;

import core.*;

import org.openqa.selenium.JavascriptExecutor;
import org.testng.ITestResult;
import org.testng.annotations.*;
import utils.VitalsDataGenerator;

public class MobileBaseTest {
    @BeforeSuite
    public void createData() throws Exception {
        //EmulatorManager.startEmulator();
        String file = VitalsDataGenerator.generateExcel();
        System.setProperty("excelPath", file);
    }

    @BeforeMethod
    @Parameters({"platform","udid","systemPort","appType","type","deviceName"})
    public void setUp(
            @Optional("") String platform,
            @Optional("") String udid,
            @Optional("8200") String systemPort,
            @Optional("") String appType,
            @Optional("") String type,
            @Optional("") String deviceName)
    {
        if (appType.isEmpty()) {
            appType = getClass().getSimpleName().contains("Guide")
                    ? "Guide"
                    : "Companion";
        }

        String resolvedPlatform =
                platform.isEmpty() ? ConfigManager.getPlatform() : platform;

        String executionType =
                type.isEmpty() ? ConfigManager.getExecutionType() : type;

        String resolvedUdid = "";
        String resolvedName = deviceName;

        if (!executionType.equalsIgnoreCase("cloud")) {

            resolvedUdid =
                    udid.isEmpty() ? DeviceManager.resolveUdid() : udid;

            resolvedName =
                    DeviceManager.resolveDeviceName(resolvedUdid);
        }

        DriverFactory.initDriver(
                resolvedPlatform,
                executionType,
                resolvedUdid,
                resolvedName,
                Integer.parseInt(systemPort),
                appType
        );
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {

        try {
            if (isBrowserStackRun()) {

                String status =
                        result.getStatus() == ITestResult.SUCCESS
                                ? "passed"
                                : "failed";

                String reason =
                        result.getStatus() == ITestResult.SUCCESS
                                ? "All steps executed successfully"
                                : "Test failed";

                ((JavascriptExecutor) DriverManager.getDriver())
                        .executeScript(
                                "browserstack_executor: {\"action\": \"setSessionStatus\", " +
                                        "\"arguments\": {\"status\":\"" + status +
                                        "\", \"reason\":\"" + reason + "\"}}"
                        );
            }

        } catch (Exception e) {
            System.out.println("BrowserStack update skipped");
        }

        DriverManager.quitDriver();
    }
    private boolean isBrowserStackRun() {
        return ConfigManager.getExecutionType()
                .equalsIgnoreCase("cloud");
    }

//    @AfterSuite(alwaysRun = true)
//    public void tearDownSuite() {
//        EmulatorManager.stopEmulator();
//    }


}
