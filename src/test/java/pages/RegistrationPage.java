package pages;

import org.openqa.selenium.*;

	public class RegistrationPage {

	    WebDriver driver;

	    public RegistrationPage(WebDriver driver){
	        this.driver = driver;
	    }

	    public void registerUser(
	            String firstName,
	            String lastName,
	            String username,
	            String password) {

	        driver.findElement(By.linkText("Register")).click();

	        driver.findElement(By.id("customer.firstName"))
	                .sendKeys(firstName);

	        driver.findElement(By.id("customer.lastName"))
	                .sendKeys(lastName);

	        driver.findElement(By.id("customer.username"))
	                .sendKeys(username);

	        driver.findElement(By.id("customer.password"))
	                .sendKeys(password);

	        driver.findElement(By.id("repeatedPassword"))
	                .sendKeys(password);

	        driver.findElement(By.xpath("//input[@value='Register']"))
	                .click();
	    }
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
