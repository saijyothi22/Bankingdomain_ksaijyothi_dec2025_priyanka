package pages;

	import org.openqa.selenium.*;

	public class UpdateProfilePage {

	    WebDriver driver;

	    public UpdateProfilePage(WebDriver driver) {
	        this.driver = driver;
	    }

	    public void updatePhone(String phoneNumber) {

	        driver.findElement(By.linkText("Update Contact Info")).click();

	        WebElement phone =
	                driver.findElement(By.id("customer.phoneNumber"));

	        phone.clear();
	        phone.sendKeys(phoneNumber);

	        driver.findElement(By.xpath("//input[@value='Update Profile']"))
	                .click();
	    }
	}