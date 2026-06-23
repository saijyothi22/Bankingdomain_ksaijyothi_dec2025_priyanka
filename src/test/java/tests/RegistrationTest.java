package tests;

import base.BaseTest;
import pages.RegistrationPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class RegistrationTest extends BaseTest {

    @Test
    public void verifyRegistration() {

        RegistrationPage register =
                new RegistrationPage(driver);

        register.registerUser(
                "Sai",
                "Jyothi",
                "User12345",
                "Password123");

        Assert.assertTrue(
                driver.getPageSource().contains("Welcome"));
    }
}