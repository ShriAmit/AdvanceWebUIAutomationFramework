package com.mycompany.tests.ui;

import com.mycompany.framework.base.BaseTest;
import com.mycompany.framework.pages.HomePage;
import com.mycompany.framework.pages.LoginPage;
import com.mycompany.framework.reporting.TestListener;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners({TestListener.class})
public class LoginTest extends BaseTest {

    @Test
    public void loginShouldSucceed_validCredentials() {
        LoginPage login = new LoginPage();
        login.enterUsername("tomsmith")
                .enterPassword("SuperSecretPassword!")
                .clickLogin();

        HomePage home = new HomePage();
        Assert.assertTrue(home.isLogoutVisible(), "Logout button should be visible after successful login");
        String msg = home.getFlashMessage();
        Assert.assertTrue(msg.contains("You logged into a secure area!"), "Flash message should confirm login: " + msg);
    }
}
