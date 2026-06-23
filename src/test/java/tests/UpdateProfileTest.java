package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;

public class UpdateProfileTest extends BaseTest
{
	@Test
	public void verifyProfileUpdate(){

	    LoginPage login = new LoginPage(driver);

	    login.login("sai", "test");

	    driver.findElement(By.linkText("Update Contact Info"))
	            .click();

	    WebElement phone =
	            driver.findElement(By.id("customer.phoneNumber"));

	    phone.clear();
	    phone.sendKeys("9876543210");

	    driver.findElement(By.xpath("//input[@value='Update Profile']"))
	            .click();

	    Assert.assertTrue(
	            driver.getPageSource()
	            .contains("Profile Updated")
	    );
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
