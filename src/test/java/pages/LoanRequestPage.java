package pages;
	import org.openqa.selenium.*;

	public class LoanRequestPage {

	    WebDriver driver;

	    public LoanRequestPage(WebDriver driver) {
	        this.driver = driver;
	    }

	    public void applyLoan(String amount, String downPayment) {

	        driver.findElement(By.linkText("Request Loan")).click();

	        driver.findElement(By.id("amount"))
	                .sendKeys(amount);

	        driver.findElement(By.id("downPayment"))
	                .sendKeys(downPayment);

	        driver.findElement(By.xpath("//input[@value='Apply Now']"))
	                .click();
	    }
	}
	