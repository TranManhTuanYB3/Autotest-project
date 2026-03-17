package utils;

import driver.DriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class ActionHelper {

    private static Actions getActions(){
        return new Actions(DriverManager.getDriver());
    }

    public static void hover(By locator){
        WaitHelper.waitForVisible(locator);
        WebElement element =
                DriverManager.getDriver().findElement(locator);
        getActions().moveToElement(element).perform();
    }

    public static void doubleClick(By locator){
        WebElement element =
                DriverManager.getDriver().findElement(locator);
        getActions().doubleClick(element).perform();
    }

    public static void rightClick(By locator){
        WebElement element =
                DriverManager.getDriver().findElement(locator);
        getActions().contextClick(element).perform();
    }

    public static void dragAndDrop(By source, By target){
        WebElement src =
                DriverManager.getDriver().findElement(source);
        WebElement dst =
                DriverManager.getDriver().findElement(target);
        getActions().dragAndDrop(src, dst).perform();
    }
}
