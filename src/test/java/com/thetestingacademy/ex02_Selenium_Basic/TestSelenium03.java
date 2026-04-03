package com.thetestingacademy.ex02_Selenium_Basic;

import org.openqa.selenium.firefox.FirefoxDriver;

public class TestSelenium03 {
    public static void main(String[] args) {

        //Selenium03
        System.getProperty("webdriver.gecko.driver","/path/geckodriver");

        FirefoxDriver driver = new FirefoxDriver();
        // new FirefoxDriver(); - This to start new selenium session
        //Session - Fresh copy of selenium started!
        //POST request to the server - firefox driver

        driver.get("https://sdet.live");
    }
}
