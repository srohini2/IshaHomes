package base;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.*;

import Utility.BrowserFactory;
import Utility.ConfigReader;

public class BaseTest {

    protected WebDriver driver;

    @BeforeClass
    @Parameters({"browser"})
    public void setup(@Optional String browserParam) throws IOException {
        ConfigReader.readconfig();

        String browser = (browserParam == null || browserParam.isBlank())
                ? ConfigReader.getKey("browser")
                : browserParam;

        driver = BrowserFactory.initDriver(browser);

        driver.manage().timeouts().implicitlyWait( Duration.ofSeconds(
                Long.parseLong(ConfigReader.getKey("implicitWaitSeconds"))
        )
);
                
        driver.get(ConfigReader.getKey("url"));
    }

    @AfterClass
    public void tearDown() {
        if(driver != null) driver.quit();
    }
}