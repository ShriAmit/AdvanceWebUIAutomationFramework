package com.mycompany.framework.pages;

import com.mycompany.framework.driver.DriverFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
    private WebDriver driver;

    @FindBy(css = "a.button") // logout button for the-internet secure area
    private WebElement logoutBtn;

    @FindBy(id = "flash") // message area
    private WebElement flashMessage;

    public HomePage() {
        this.driver = DriverFactory.getDriver();
        PageFactory.initElements(driver, this);
    }

    public boolean isLogoutVisible() {
        try {
            return logoutBtn.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getFlashMessage() {
        try {
            return flashMessage.getText();
        } catch (Exception e) {
            return "";
        }
    }
}
