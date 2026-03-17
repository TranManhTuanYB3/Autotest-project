package utils;

import driver.DriverManager;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.io.File;
import java.io.IOException;

public class ScreenshotHelper {

    public static void capture(String name) throws IOException {
        File folder = new File("reports");

        if(!folder.exists()){
            folder.mkdirs();
        }

        TakesScreenshot ts = (TakesScreenshot) DriverManager.getDriver();

        File src = ts.getScreenshotAs(OutputType.FILE);

        File dest = new File(folder + "/" + name + ".png");

        FileUtils.copyFile(src,dest);
    }
}
