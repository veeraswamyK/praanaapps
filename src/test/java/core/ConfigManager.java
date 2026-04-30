package core;

import java.io.InputStream;
import java.util.Properties;

public class ConfigManager {

    private static final Properties properties = new Properties();

    static {
        try (InputStream input = ConfigManager.class
                .getClassLoader()
                .getResourceAsStream("config/config.properties")) {
            if (input != null) properties.load(input);
        } catch (Exception e) {
            throw new RuntimeException("Failed to load config.properties", e);
        }
    }

    public static String get(String key, String defaultValue) {
        return System.getProperty(key, properties.getProperty(key, defaultValue));
    }

    public static String getPlatform()       { return get("platform",       "ANDROID").trim(); }
    public static String getExecutionType()  { return get("executionType",  "local-emulator").trim(); }
    //public static String getAndroidAppPath() { return get("androidAppPath", "apps/praana2.apk"); }
    public static String getIosAppPath()     { return get("iosAppPath",     "apps/app.ipa"); }
    public static String getBundleId()       { return get("iosBundleId",    ""); }
    public static String getCloudUrl()       { return get("cloudUrl",       "https://hub-cloud.browserstack.com/wd/hub"); }
    public static String getApiBaseUrl()      { return get("apiBaseUrl",  "https://fakestoreapi.com"); }
    public static String getAuthBaseUrl()      { return get("authBaseUrl",  "https://backend-api.docseva.com/qa2"); }
    public static String getBsUser()  { return System.getProperty("bsUser",  properties.getProperty("bsUser")); }
    public static String getBsKey()   { return System.getProperty("bsKey",   properties.getProperty("bsKey")); }
    public static String getBsAppId() { return System.getProperty("bsAppId", properties.getProperty("bsAppId")); }
    public static String getBsOtherAppId(){return System.getProperty("bsOtherAppId",properties.getProperty("bsOtherAppId"));}
}
