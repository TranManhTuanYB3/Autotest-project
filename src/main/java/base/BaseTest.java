package base;

import config.ConfigReader;
import driver.DriverFactory;
import driver.DriverManager;
import org.testng.annotations.*;

public class BaseTest {

    @BeforeMethod
    @Parameters("browser")
    public void setup(String browser) {
        DriverFactory.initDriver(browser);
        DriverManager.getDriver().get(
                ConfigReader.get("baseUrl") + "/public"
        );
    }

    @AfterMethod
    public void tearDown(){
        DriverManager.quitDriver();
    }
}
