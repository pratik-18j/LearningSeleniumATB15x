package com.thetestingacademy.ex03_Locators;

import io.qameta.allure.Description;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class TestSelenium16_LinkTest_PartialLinkedTest {

    @Description("Verify that we create account Negative TC")
    @Test
    public void test_vwo_login(){

        WebDriver driver = new ChromeDriver();
        driver.get("https://app.vwo.com");
        driver.manage().window().maximize();

//        WebElement free_trail = driver.findElement(By.linkText("Start a FREE TRIAL"));
//        free_trail.click();

        WebElement free_trail = driver.findElement(By.partialLinkText("a FREE"));
        free_trail.click();

        driver.quit();


    }

}
