package tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;

public class LoanRequestTest extends BaseTest
{
	@Test
	public void verifyLoanRequest(){

	    LoginPage login = new LoginPage(driver);

	    login.login("sai", "test");

	    driver.findElement(By.linkText("Request Loan"))
	            .click();

	    driver.findElement(By.id("amount"))
	            .sendKeys("10000");

	    driver.findElement(By.id("downPayment"))
	            .sendKeys("1000");

	    driver.findElement(By.xpath("//input[@value='Apply Now']"))
	            .click();

	    Assert.assertTrue(
	            driver.getPageSource()
	            .contains("Loan Request Processed")
	    );
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
