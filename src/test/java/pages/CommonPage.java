package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CommonPage extends BasePage {

    private static final By TOAST_TITLE = By.xpath("//div[contains(@class,'message-text')]");
    private static final By TOAST_CONTENT = By.xpath("//div[contains(@class,'sub-text')]");
    private static final By BTN_CLOSE_TOAST = By.xpath("//app-toast//mat-icon[text()='close']");

    public void waitForToastAfterLogin() {
        waitVisible(TOAST_TITLE);
    }

    public String getToastTitle() {
        waitVisible(TOAST_TITLE);
        return getText(TOAST_TITLE);
    }

    public String getToastContent() {
        waitVisible(TOAST_CONTENT);
        return getText(TOAST_CONTENT);
    }

    public void closeToastIfPresent() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.elementToBeClickable(BTN_CLOSE_TOAST));
            click(BTN_CLOSE_TOAST);
        } catch (Exception ignored) {
        }
    }
}
