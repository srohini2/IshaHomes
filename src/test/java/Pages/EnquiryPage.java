package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class EnquiryPage {

    public EnquiryPage(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

    // Email address (exact from your screenshot)
    @FindBy(xpath = "//a[contains(@href,'mailto')]")
    private WebElement emailAddress;

    public String getEmailAddress() {
        return emailAddress.getText();
    }
}
