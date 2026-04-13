package Utility;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class ScreenshotUtil {

    private WebDriver driver;
    private String baseDir;

    public ScreenshotUtil(WebDriver driver) {
        this.driver = driver;
        this.baseDir = ConfigReader.getKey("screenshots.dir");
        new File(baseDir).mkdirs();
    }

    public void captureScreenshot(String name) {
        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        File dest = new File(baseDir + "/" + name + ".png");
        try {
            FileUtils.copyFile(src, dest);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}