package Utility;

import java.time.Duration;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PopupHandler {

    public static void closeLiveChatIfPresent(WebDriver driver) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

            // If more than 1 popup type can appear, check multiple:
            By liveChatClose = By.id("livchat_close");

            if (driver.findElements(liveChatClose).size() > 0) {
                WebElement closeBtn = wait.until(ExpectedConditions.elementToBeClickable(liveChatClose));
                closeBtn.click();
                Thread.sleep(300);
                System.out.println("Live chat popups are closed\n");
            }

        } catch (Exception e) {
            // Ignore if popup not present
        }
    }
}