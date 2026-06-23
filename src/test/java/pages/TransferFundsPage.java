package pages;

import org.openqa.selenium.*;

public class TransferFundsPage {

    WebDriver driver;

    public TransferFundsPage(WebDriver driver) {
        this.driver = driver;
    }

    public void transferAmount(String amount) {

        driver.findElement(By.linkText("Transfer Funds")).click();

        driver.findElement(By.id("amount")).sendKeys(amount);

        driver.findElement(By.xpath("//input[@value='Transfer']"))
                .click();
    }
}