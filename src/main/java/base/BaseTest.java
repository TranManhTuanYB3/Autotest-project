package base;

import config.ConfigReader;
import driver.DriverFactory;
import driver.DriverManager;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.annotations.*;

public class BaseTest {

    protected static final Logger log = LoggerFactory.getLogger(BaseTest.class);

    @BeforeMethod
    @Parameters("browser")
    public void setup(@Optional("chrome") String browser) {
        log.info("Starting test with browser: {}", browser);
        DriverFactory.initDriver(browser);
        String url = ConfigReader.get("baseUrl") + "/public";
        DriverManager.getDriver().get(url);
        log.debug("Navigated to {}", url);
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(){
        log.info("Tearing down driver");
        DriverManager.quitDriver();
    }
}
