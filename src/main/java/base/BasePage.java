package base;

import config.ConfigReader;
import org.openqa.selenium.*;

import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import utils.WaitHelper;
import driver.DriverManager;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class BasePage {

    protected WebDriver driver;

    public BasePage() {
        driver = DriverManager.getDriver();
    }

    protected void openUrl(String path){
        driver.get(ConfigReader.get("baseUrl") + path);
    }

    protected WebElement getElement(By locator){
        WaitHelper.waitForVisible(locator);
        return driver.findElement(locator);
    }

    protected List<WebElement> findAll(By locator){
        WaitHelper.waitForPresence(locator);
        return driver.findElements(locator);
    }

    protected void click(By locator){
        WaitHelper.waitForClickable(locator);
        driver.findElement(locator).click();
    }

    protected void jsClick(By locator){
        WebElement element = getElement(locator);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", element);
    }

    protected void setText(By locator, String text){
        WebElement element = getElement(locator);
        element.clear();
        element.sendKeys(text);
    }

    protected void clear(By locator){
        getElement(locator).clear();
    }

    protected String getText(By locator){
        return getElement(locator).getText();
    }

    protected String getAttribute(By locator, String attribute){
        return getElement(locator).getAttribute(attribute);
    }

    protected boolean isDisplayed(By locator){
        try{
            return getElement(locator).isDisplayed();
        }catch(NoSuchElementException | TimeoutException | StaleElementReferenceException e){
            return false;
        }
    }

    protected boolean isEnabled(By locator){
        return getElement(locator).isEnabled();
    }

    protected void selectByText(By locator, String text){
        Select select = new Select(getElement(locator));
        select.selectByVisibleText(text);
    }

    protected void selectByValue(By locator, String value){
        Select select = new Select(getElement(locator));
        select.selectByValue(value);
    }

    protected void selectMatOption(By dropdown, String optionText){
        click(dropdown);
        By option = By.xpath(
                "//mat-option//span[normalize-space()=" + toXPathLiteral(optionText) + "]"
        );
        waitVisible(option);
        scrollTo(option);
        click(option);
    }

    protected void selectMatOptions(By dropdown, List<String> options){
        click(dropdown);
        for(String optionText : options){
            By option = By.xpath(
                    "//mat-option//span[normalize-space()=" + toXPathLiteral(optionText) + "]"
            );
            waitVisible(option);
            scrollTo(option);
            click(option);
        }
        click(By.tagName("body"));
    }

    private String toXPathLiteral(String value) {
        if (value.contains("'") && value.contains("\"")) {
            String[] parts = value.split("'");
            StringBuilder builder = new StringBuilder("concat(");
            for (int i = 0; i < parts.length; i++) {
                if (i > 0) {
                    builder.append(", \"'\", ");
                }
                builder.append("'").append(parts[i]).append("'");
            }
            builder.append(")");
            return builder.toString();
        }
        if (value.contains("'")) {
            return "\"" + value + "\"";
        }
        return "'" + value + "'";
    }

    protected void hover(By locator){
        new Actions(driver)
                .moveToElement(getElement(locator))
                .perform();
    }

    protected void doubleClick(By locator){
        new Actions(driver)
                .doubleClick(getElement(locator))
                .perform();
    }

    protected void rightClick(By locator){
        new Actions(driver)
                .contextClick(getElement(locator))
                .perform();
    }

    protected void dragAndDrop(By source, By target){
        new Actions(driver)
                .dragAndDrop(getElement(source), getElement(target))
                .perform();
    }

    protected void scrollTo(By locator){
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", getElement(locator));
    }

    protected void scrollToBottom(){
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(0, document.body.scrollHeight)");
    }

    protected void waitVisible(By locator){
        WaitHelper.waitForVisible(locator);
    }

    protected void waitClickable(By locator){
        WaitHelper.waitForClickable(locator);
    }

    protected void waitPresence(By locator){
        WaitHelper.waitForPresence(locator);
    }

    protected void waitOverlayGone(){
        WaitHelper.waitForInvisibility(By.cssSelector(".cdk-overlay-backdrop"));
    }

    protected void verifyText(By locator, String expected){
        Assert.assertEquals(getText(locator), expected);
    }

    protected void verifyDisplayed(By locator){
        Assert.assertTrue(isDisplayed(locator), "Expected element is displayed: " + locator);
    }

    public void verifyUrlContains(String urlPart){
        WaitHelper.waitForUrlContains(urlPart);
        Assert.assertTrue(
                driver.getCurrentUrl().contains(urlPart),
                "Expected URL contains: " + urlPart
        );
    }

    protected void acceptAlert(){
        driver.switchTo().alert().accept();
    }

    protected void dismissAlert(){
        driver.switchTo().alert().dismiss();
    }

    protected void switchToFrame(By locator){
        driver.switchTo().frame(getElement(locator));
    }

    protected void switchToDefault(){
        driver.switchTo().defaultContent();
    }

    protected void switchToTab(int index){
        List<String> tabs = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(tabs.get(index));
    }
}

