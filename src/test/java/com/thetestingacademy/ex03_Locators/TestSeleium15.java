package com.thetestingacademy.ex03_Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TestSeleium15 {

    @Test
    public void test_app_vwo_com() throws InterruptedException {

        //Manage driver
        WebDriver driver = new ChromeDriver();
        driver.get("https://app.vwo.com");
        driver.manage().window().maximize();

        //Locators
        //Step1: Find the email and enter the email id: admin@admin.com
        //Step2: Find the password and enter the password: 123
        //Step3: Find the submit and click the button
        //Step4: wait for sometime.
        //Step5: Verify the message error message.

        //Step1: Find the email and enter the email id: admin@admin.com
        WebElement email_input_box = driver.findElement(By.id("login-username"));
        email_input_box.sendKeys("admin@gamil.com");

        //Step2: Find the password and enter the password: 123
        WebElement password = driver.findElement(By.name("password"));
        password.sendKeys("pass123");


        //Step3: Find the submit and click the button
        WebElement login_button = driver.findElement(By.id("js-login-btn"));
        login_button.click();


        //Step4: wait for sometime.
        Thread.sleep(5000);


        //Step5: Verify the message error message.
        WebElement error_message = driver.findElement(By.id("js-notification-box-msg"));
        System.out.println(error_message);





        //Assertions
        //Actual Result = error_message
        //Expected Result = Your email, password, IP address or location did not match
        Assert.assertEquals(error_message.getText(),"Your email, password, IP address or location did not match");

        //Quit
        driver.quit();

    }
}
