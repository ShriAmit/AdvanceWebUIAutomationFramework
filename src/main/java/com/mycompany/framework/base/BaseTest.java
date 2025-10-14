package com.mycompany.framework.base;

import com.mycompany.framework.config.ConfigManager;
import com.mycompany.framework.driver.DriverFactory;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        String browser = ConfigManager.getBrowser();
        boolean headless = Boolean.parseBoolean(System.getProperty("headless", ConfigManager.get("headless")));
        DriverFactory.initDriver(browser, headless);
        DriverFactory.getDriver().get(ConfigManager.getBaseUrl());
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        DriverFactory.quitDriver();
    }
}
