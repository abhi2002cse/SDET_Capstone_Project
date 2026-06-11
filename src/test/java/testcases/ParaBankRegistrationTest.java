package testcases;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.ParaBankRegistrationPage;
import pages.ParaBankLoginPage;
import pages.ParaBankHomePage;

public class ParaBankRegistrationTest
        extends BaseTest {

    @Test
    public void verifyRegistrationAndLogin() {

        driver.get(
            "https://parabank.parasoft.com/parabank/register.htm");

        ParaBankRegistrationPage registerPage =
                new ParaBankRegistrationPage(driver);

        ParaBankHomePage homePage =
                new ParaBankHomePage(driver);

        ParaBankLoginPage loginPage =
                new ParaBankLoginPage(driver);

        String username =
                registerPage.registerUser();

        String pageText =
                driver.getPageSource();

        Assert.assertTrue(
                pageText.contains("Welcome") ||
                pageText.contains("Your account was created successfully"),
                "Registration was not successful");

        System.out.println(
                "Registration Successful");

        homePage.logout();

        loginPage.login(
                username,
                "Password123");

        Assert.assertTrue(
                driver.getPageSource()
                      .contains("Accounts Overview"));

        System.out.println(
                "Login Successful");
    }
}

