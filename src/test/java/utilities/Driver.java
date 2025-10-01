package utilities;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Driver {


    private static WebDriver driver;
    private static WebDriverWait wait;

    private Driver() {
    }


    public static WebDriver getDriver() {
        if (driver == null) {

            switch (ConfigReader.getProperty("browser").toLowerCase()) {
                case "firefox":
                    driver = new FirefoxDriver();
                    break;
                case "edge":
                    driver = new EdgeDriver();
                    break;
                case "headless":
                    driver = new ChromeDriver(new ChromeOptions().addArguments("--headless"));
                    break;
                default:
                    driver = new ChromeDriver();
            }
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

            // Init WebDriverWait with 10s default
            wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        }
        return driver;
    }


    public static WebDriverWait getWait() {
        if (wait == null) {
            getDriver(); // Initialize driver first if not yet
        }
        return wait;
    }
    public static void closeDriver() {

        if (driver != null) {
            driver.quit();
            driver = null;
            wait = null;
        }
    }


}
