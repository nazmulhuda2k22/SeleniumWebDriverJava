package base;

import static org.testng.Assert.assertEquals;

import org.testng.annotations.Test;

import src.main.java.pages.LoginPage;
import src.main.java.pages.SecureAreaPage;


public class LoginTests extends BaseTests {

    @Test
    public void testSuccessfulLogin() {
        LoginPage loginPage = homePage.clickFormAuthentication();
        loginPage.setUsername("tomsmith");
        loginPage.setPassword("SuperSecretPassword!");
        SecureAreaPage secureAreaPage = loginPage.clickLoginButton();
        assertEquals(secureAreaPage.getAlertText(), "You logged into a secure area!", "Alert text is incorrect");
    }

}
