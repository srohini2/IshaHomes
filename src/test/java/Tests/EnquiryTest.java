package Tests;

import Pages.HomePage;
import Pages.CompletedProjectsPage;
import Pages.EnquiryPage;
import Utility.PopupHandler;
import Utility.ScreenshotUtil;
import base.BaseTest;

import java.util.List;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class EnquiryTest extends BaseTest {

	@Test
	public void verifyProjectsAndContactUs() throws Exception {

	    HomePage home = new HomePage(driver);
	    CompletedProjectsPage cp = new CompletedProjectsPage(driver);
	    EnquiryPage enquiry = new EnquiryPage(driver);
	    ScreenshotUtil shot = new ScreenshotUtil(driver);
	    

      // Close popup on home page
      PopupHandler.closeLiveChatIfPresent(driver);

	    
	    // 1) Navigate to Completed Projects
	    home.goToCompletedProjects();
	    PopupHandler.closeLiveChatIfPresent(driver); 

	    // 2) SCROLL IN SMALL STEPS (Elementor lazy load requires step-scroll)
	    JavascriptExecutor js = (JavascriptExecutor) driver;
	    for (int i = 0; i < 12; i++) { 
	        js.executeScript("window.scrollBy(0, 500)");
	        Thread.sleep(700);
	    }

	    // 3) NOW fetch visible projects after full scroll
	    List<WebElement> list = cp.getVisibleProjects();
	    int total = list.size();
	    System.out.println("Total Completed Projects: " + total);

	    Assert.assertTrue(total > 0, "No projects found!.");

	    // 4) Print first five
	    System.out.println("\nFIRST FIVE PROJECTS:");
	    for (int i = 0; i < Math.min(5, total); i++) {
	        System.out.println((i + 1) + ". " + list.get(i).getText());
	    }

	    // 5) Scroll a bit more to reveal footer contact-us
	    js.executeScript("window.scrollBy(0, 300)");
	    Thread.sleep(600);

	    // 6) Click Contact Us (footer)
	    cp.clickFooterContactUs();
	    PopupHandler.closeLiveChatIfPresent(driver); 

	    // 7) Scroll slightly to reveal email on Contact page
	    js.executeScript("window.scrollBy(0, 350)");
	    Thread.sleep(800);

	    // 8) Extract email
	    String email = enquiry.getEmailAddress();
	    System.out.println("\nEMAIL: " + email);

	    // 9) Screenshot
	    shot.captureScreenshot("ContactUsEmail");
	}
}