package com.mycompany.framework.reporting;

import com.mycompany.framework.driver.DriverFactory;
import io.qameta.allure.Allure;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.nio.file.Paths;

public class TestListener implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {
        try {
            byte[] src = ((TakesScreenshot) DriverFactory.getDriver()).getScreenshotAs(OutputType.BYTES);
            String name = result.getName() + ".png";
            String destDir = Paths.get("target", "screenshots").toString();
            new File(destDir).mkdirs();
            String dest = Paths.get(destDir, name).toString();
            FileUtils.writeByteArrayToFile(new File(dest), src);
            // attach to allure
            Allure.addAttachment(name, new ByteArrayInputStream(src));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override public void onStart(ITestContext context) {}
    @Override public void onFinish(ITestContext context) {}
    @Override public void onTestStart(ITestResult result) {}
    @Override public void onTestSuccess(ITestResult result) {}
    @Override public void onTestSkipped(ITestResult result) {}
    @Override public void onTestFailedButWithinSuccessPercentage(ITestResult result) {}
}
