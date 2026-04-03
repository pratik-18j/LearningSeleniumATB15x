package com.thetestingacademy.ex02_Selenium_Basic;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import static org.assertj.core.api.Assertions.*;

public class TestSelenium09_Assertion_TestNg {

    @Test
    public void test_selenium_01(){

        WebDriver driver = new ChromeDriver();
        driver.get("https://google.com");

        //TestNG
        Assert.assertEquals(driver.getCurrentUrl(),"https://www.google.com/");
        Assert.assertEquals(driver.getTitle(),"Google");



        //AssertJ
        assertThat(driver.getCurrentUrl()).isNotBlank().isNotEmpty().isNotNull();

        driver.quit();
    }
}
