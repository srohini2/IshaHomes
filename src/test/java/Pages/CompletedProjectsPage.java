package Pages;

import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CompletedProjectsPage {

    WebDriver driver;

    public CompletedProjectsPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//h2[contains(@class,'item-title')]")
    private List<WebElement> projectTitles;

    @FindBy(xpath = "//span[@class='elementor-icon-list-text' and normalize-space()='Contact Us']")
    private WebElement footerContactUs;

    public void scrollUntilAllProjectsLoad() throws InterruptedException {
        JavascriptExecutor js = (JavascriptExecutor) driver;

        long lastHeight = (long) js.executeScript("return document.body.scrollHeight");

        while(true) {
            js.executeScript("window.scrollTo(0, document.body.scrollHeight)");
            Thread.sleep(1500);

            long newHeight = (long) js.executeScript("return document.body.scrollHeight");
            if(newHeight == lastHeight)
                break;

            lastHeight = newHeight;
        }
    }

    public List<WebElement> getVisibleProjects() {
           return projectTitles.stream()
                   .filter(WebElement::isDisplayed)
                   .collect(Collectors.toList());
       }


    public void clickFooterContactUs() {
        footerContactUs.click();
    }
}