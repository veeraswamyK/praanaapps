package core;

import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;
import utils.LoggerUtil;

public class AppiumServerManager {

    private static AppiumDriverLocalService service;

    private AppiumServerManager() {}

    public synchronized static void startServer() {

        if (service == null || !service.isRunning()) {

            service = new AppiumServiceBuilder()
                    .withIPAddress("127.0.0.1")
                    .usingPort(4723)
                    .build();

            service.start();

            LoggerUtil.info(
                    "Appium server started: " + getServerUrl()
            );
        }
    }

    public synchronized static void stopServer() {

        if (service != null && service.isRunning()) {
            service.stop();
            LoggerUtil.info("Appium server stopped");
        }
    }

    public static boolean isRunning() {
        return service != null && service.isRunning();
    }

    public static String getServerUrl() {

        if (service == null) {
            return "http://127.0.0.1:4723";
        }

        return service.getUrl()
                .toString()
                .replace("0.0.0.0", "127.0.0.1");
    }
}