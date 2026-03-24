package utils;

import config.ConfigReader;
import driver.DriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class WaitHelper {

    private static final int DEFAULT_TIMEOUT_SECONDS = 10;

    private static int getTimeoutSeconds() {
        String rawValue = ConfigReader.get("explicitWaitTimeoutSeconds", String.valueOf(DEFAULT_TIMEOUT_SECONDS));
        try {
            return Integer.parseInt(rawValue);
        } catch (NumberFormatException ignored) {
            return DEFAULT_TIMEOUT_SECONDS;
        }
    }

    private static WebDriverWait getWait() {
        return new WebDriverWait(
                DriverManager.getDriver(),
                Duration.ofSeconds(getTimeoutSeconds())
        );
    }

    public static void waitForVisible(By locator) {
        getWait().until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public static void waitForClickable(By locator) {
        getWait().until(ExpectedConditions.elementToBeClickable(locator));
    }

    public static void waitForPresence(By locator) {
        getWait().until(ExpectedConditions.presenceOfElementLocated(locator));
    }

    public static void waitForInvisibility(By locator) {
        getWait().until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }

    public static void waitForText(By locator, String text) {
        getWait().until(ExpectedConditions.textToBePresentInElementLocated(locator, text));
    }

    public static void waitForUrlContains(String urlPart){
        getWait().until(ExpectedConditions.urlContains(urlPart));
    }

    public static void waitForAngularOverlay(){
        By overlay = By.cssSelector(".cdk-overlay-pane");
        getWait().until(ExpectedConditions.invisibilityOfElementLocated(overlay));
    }
}
