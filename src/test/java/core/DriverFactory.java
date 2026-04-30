package core;

import constants.FrameworkConstants;
import constants.MobileConstants;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;
import org.openqa.selenium.MutableCapabilities;

import java.net.URL;
import java.time.Duration;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class DriverFactory {

    public static void initDriver(String platform, String type, String udid, String deviceName, int systemPort,String appType) {
        try {
            URL url = resolveServerUrl(type);
            AndroidDriver driver = (AndroidDriver) (platform.equalsIgnoreCase(MobileConstants.IOS)
                                ? createIosDriver(url, type, udid, deviceName)
                                : createAndroidDriver(url, type, udid, deviceName, systemPort, appType));
            if (!type.equalsIgnoreCase("cloud")) {
                ensureAppsInstalled(driver);
            }
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(FrameworkConstants.IMPLICIT_WAIT));
            DriverManager.setDriver(driver);
        } catch (Exception e) {
            throw new RuntimeException("Driver initialization failed", e);
        }
    }

    private static URL resolveServerUrl(String type) throws Exception {
        if (type.equalsIgnoreCase("cloud")) return new URL(ConfigManager.getCloudUrl());
        if (!AppiumServerManager.isRunning()) {
            AppiumServerManager.startServer();
        }
        return new URL(AppiumServerManager.getServerUrl());
    }

    private static AppiumDriver createAndroidDriver(URL url, String type, String udid, String deviceName, int systemPort,String appType) {
        UiAutomator2Options options = new UiAutomator2Options();
        options.setAutomationName(MobileConstants.AUTOMATION_ANDROID);
        options.setPlatformName(MobileConstants.ANDROID);
        if (type.equalsIgnoreCase("cloud")) {
            applyCloudCapabilities(options, deviceName);
        } else {
            options.setUdid(udid);
            options.setDeviceName(deviceName);
//            options.setAvd("Pixel_7");
//            options.setAvdLaunchTimeout(Duration.ofMinutes(3));
//            options.setAvdReadyTimeout(Duration.ofMinutes(3));
            options.setSystemPort(systemPort);
            //options.setApp(System.getProperty("user.dir") + "/" + ConfigManager.getAndroidAppPath());
            if (appType.equalsIgnoreCase("Companion")) {
                options.setApp(System.getProperty("user.dir")
                        + "/apps/praana3.apk");

            } else if (appType.equalsIgnoreCase("Guide")) {
                options.setApp(System.getProperty("user.dir")
                        + "/apps/praana2.apk");
            }
        }
        options.setAppWaitActivity("*");
//        if(){
//            fullReset = true;
//            noReset   = false;
//        }else{
//            fullReset = false;
//            noReset   = true;
//        }
//        options.setNoReset(true);
//        options.setFullReset(false);
        options.autoGrantPermissions();
        options.setNewCommandTimeout(Duration.ofSeconds(600));
        options.setAppWaitDuration(Duration.ofSeconds(60));
        return new AndroidDriver(url, options);
    }

    private static AppiumDriver createIosDriver(URL url, String type, String udid, String deviceName) {
        XCUITestOptions options = new XCUITestOptions();
        options.setAutomationName(MobileConstants.AUTOMATION_IOS);
        options.setPlatformName(MobileConstants.IOS);
        if (type.equalsIgnoreCase("cloud")) {
            applyCloudCapabilities(options, deviceName);
        } else {
            options.setUdid(udid);
            options.setDeviceName(deviceName);
            options.setApp(System.getProperty("user.dir") + "/" + ConfigManager.getIosAppPath());
            options.setBundleId(ConfigManager.getBundleId());
        }
        return new IOSDriver(url, options);
    }

    private static void applyCloudCapabilities(MutableCapabilities options, String deviceName) {
        String user = System.getProperty("bsUser",  ConfigManager.getBsUser());
        String key  = System.getProperty("bsKey",   ConfigManager.getBsKey());
        String app  = System.getProperty("bsAppId", ConfigManager.getBsAppId());
        String otherApp = System.getProperty("bsOtherAppId",ConfigManager.getBsOtherAppId());
        if (user == null || key == null || app == null)
            throw new RuntimeException("BrowserStack credentials missing");
        Map<String, Object> bstack = new HashMap<>();
        bstack.put("userName",    user);
        bstack.put("accessKey",   key);
        bstack.put("projectName", "Praana Mobile Automation");
        bstack.put("buildName",   "Build 1.0");
        bstack.put("sessionName", "Test");
        bstack.put("deviceName",  deviceName);
        //bstack.put("autoGrantPermissions", true);
        //bstack.put("deviceOrientation", "portrait");
        options.setCapability("bstack:options", bstack);
        options.setCapability("app", app);
        options.setCapability("otherApps",
                Arrays.asList(otherApp));
    }
    private static void ensureAppsInstalled(AndroidDriver driver) {

        String guidePkg = "com.aarogyatech.praanaGuide";
        String companionPkg = "com.aarogyatech.praanaCompanion";

        String guideApk = System.getProperty("user.dir") + "/apps/praana2.apk";
        String companionApk = System.getProperty("user.dir") + "/apps/praana3.apk";

        if (!driver.isAppInstalled(guidePkg)) {
            driver.installApp(guideApk);
        }

        if (!driver.isAppInstalled(companionPkg)) {
            driver.installApp(companionApk);
        }
    }
}
