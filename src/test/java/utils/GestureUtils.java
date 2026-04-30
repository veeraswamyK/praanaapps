package utils;

import core.DriverManager;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.interactions.Pause;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;

import java.time.Duration;
import java.util.Collections;

public class GestureUtils {

    public static void swipeUp() {
        AppiumDriver driver = DriverManager.getDriver();
        Dimension size = driver.manage().window().getSize();
        int startX = size.getWidth() / 2;
        int startY = (int) (size.getHeight() * 0.8);
        int endY   = (int) (size.getHeight() * 0.3);
        performSwipe(driver, startX, startY, startX, endY);
    }
    public static void closeKeyboard() {
        AppiumDriver driver = DriverManager.getDriver();
        try {
            ((AndroidDriver) driver).pressKey(new KeyEvent(AndroidKey.BACK));
        } catch (Exception ignored) {
        }
    }
    public static void ContainerScroll(By indiacode) {
        AppiumDriver driver = DriverManager.getDriver();
        Dimension size = driver.manage().window().getSize();

        int startX = size.width / 2;
        int startY = (int) (size.height * 0.70);
        int endY = (int) (size.height * 0.50);

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");

        Sequence swipe = new Sequence(finger, 1);
        swipe.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, startY));
        swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        swipe.addAction(new Pause(finger, Duration.ofMillis(500))); // longer hold
        swipe.addAction(finger.createPointerMove(Duration.ofMillis(1200), PointerInput.Origin.viewport(), startX, endY)); // slower move
        swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(Collections.singletonList(swipe));
    }

    public static void swipeDown() {
        AppiumDriver driver = DriverManager.getDriver();
        Dimension size = driver.manage().window().getSize();
        int startX = size.getWidth() / 2;
        int startY = (int) (size.getHeight() * 0.3);
        int endY   = (int) (size.getHeight() * 0.8);
        performSwipe(driver, startX, startY, startX, endY);
    }
    public static void scrollToElementByText(By text) {
        AppiumDriver driver = DriverManager.getDriver();
        driver.findElement(
                AppiumBy.androidUIAutomator(
                        "new UiScrollable(new UiSelector().scrollable(true))" +
                                ".scrollIntoView(new UiSelector().textContains(\"" + text + "\"))"
                )
        );
    }

    public static void scrollToElement(By locator) {
        AppiumDriver driver = DriverManager.getDriver();
        String previousSource = "";
        String currentSource  = driver.getPageSource();
        while (!currentSource.equals(previousSource)) {
            if (!driver.findElements(locator).isEmpty()) return;
            swipeUp();
            previousSource = currentSource;
            currentSource  = driver.getPageSource();
        }
        throw new NoSuchElementException("Element not found after full scroll");
    }

    private static void performSwipe(AppiumDriver driver, int fromX, int fromY, int toX, int toY) {
        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence swipe = new Sequence(finger, 1);
        swipe.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), fromX, fromY));
        swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        swipe.addAction(finger.createPointerMove(Duration.ofMillis(600), PointerInput.Origin.viewport(), toX, toY));
        swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
        driver.perform(Collections.singletonList(swipe));
    }
    public static void scrollToInstance(String instance) {
        AppiumDriver driver = DriverManager.getDriver();

        driver.findElement(
                AppiumBy.androidUIAutomator(
                        "new UiScrollable(new UiSelector().scrollable(true))"
                                + ".scrollIntoView("
                                + "new UiSelector().className(\"android.widget.EditText\").instance(\" "+ instance +"\"))"
                )
        );
    }
}
