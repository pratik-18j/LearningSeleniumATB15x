package com.thetestingacademy.ex02_Selenium_Basic;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class TestSelenium13_NoHTTP {
    public static void main(String[] args) {

        WebDriver driver = new FirefoxDriver();

        driver.get("google.com");

        //Without http it will not working and it will throw an InvalidArgumentException
    }

}
