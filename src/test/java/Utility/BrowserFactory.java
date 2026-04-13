package Utility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class BrowserFactory {

    static WebDriver driver;

    public static WebDriver initDriver(String browser)
    {
        if(browser == null) browser = "chrome";

        switch(browser.toLowerCase()) {

            case "edge":
                WebDriverManager.edgedriver().setup();
                driver = new EdgeDriver();
                break;

            case "chrome":
            default:
                WebDriverManager.chromedriver().setup();
                ChromeOptions opt = new ChromeOptions();
                opt.addArguments("--start-maximized");
                driver = new ChromeDriver(opt);
        }

        driver.manage().window().maximize();
        return driver;
    }

}