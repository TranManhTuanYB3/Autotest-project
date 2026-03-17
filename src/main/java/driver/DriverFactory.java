package driver;

import org.openqa.selenium.WebDriver;

import java.time.Duration;

public class DriverFactory {

    public static void initDriver(String browser){

        WebDriver driver = BrowserFactory.createDriver(browser);

        DriverManager.setDriver(driver);

        DriverManager.getDriver().manage().window().maximize();

        DriverManager.getDriver()
                .manage()
                .timeouts()
                .implicitlyWait(Duration.ofSeconds(5));
    }
}
