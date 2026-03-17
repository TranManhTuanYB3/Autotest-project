package driver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class BrowserFactory {

    public static WebDriver createDriver(String browser) {
        if (browser == null) {
            System.out.println("Browser not specified. Using Chrome as default.");
            return new ChromeDriver();
        }

        return switch (browser.toLowerCase()) {
            case "chrome" -> new ChromeDriver();
            case "edge" -> new EdgeDriver();
            case "firefox" -> new FirefoxDriver();
            default -> {
                System.out.println("Browser " + browser + " not supported. Using Chrome as default.");
                yield new ChromeDriver();
            }
        };
    }
}
