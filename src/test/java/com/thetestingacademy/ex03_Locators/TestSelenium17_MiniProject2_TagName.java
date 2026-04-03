package com.thetestingacademy.ex03_Locators;

import io.qameta.allure.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TestSelenium17_MiniProject2_TagName {

    @Owner("Pratik")      //Owner of the test case
    @Severity(SeverityLevel.BLOCKER)
    @TmsLink("https://bugz.attlasian.net.browse.BUG-17")    //Test case where it is linked to
    @Description("Verify the error message comes after the invalid email signup")
    @Test
    public void vwo_freeTrail_error_verify(){

//        WebDriver driver = new ChromeDriver();
//        driver.get("https://app.vwo.com");
//        driver.manage().window().maximize();



//
//        WebElement free_trail = driver.findElement(By.partialLinkText("a FREE"));
//        free_trail.click();
//
//        Assert.assertTrue(driver.getCurrentUrl().contains("free-trail"));

        WebDriver driver = new ChromeDriver();
        driver.get("https://vwo.com/free-trial/?utm_medium=website&utm_source=login-page&utm_campaign=mof_eg_loginpage");

//        WebElement business_email = driver.findElement(By.id("page-v1-step1-email"));
//        business_email.sendKeys("min");

        WebElement check_box = driver.findElement(By.name("gdpr_consent_checkbox"));
        check_box.click();

        WebElement submit_button = driver.findElement(By.tagName("button"));
        submit_button.click();

        WebElement error_message = driver.findElement(By.className("invalid-reason"));
        Assert.assertEquals(error_message.getText(),"A value for this field is required.");

        driver.quit();


    }
}
