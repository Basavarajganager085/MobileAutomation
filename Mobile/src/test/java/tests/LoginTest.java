package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;
import core.DriverManager;

public class LoginTest extends BaseTest {

    @Test
    public void validLoginNavigatesToHome() {
        LoginPage loginPage = new LoginPage(DriverManager.getDriver());
        HomePage homePage = loginPage.login("testuser", "Pass@123");

        Assert.assertTrue(homePage.isWelcomeBannerDisplayed(),
                "Welcome banner not displayed after login");
    }
}