package com.thetestingacademy.ex02_Selenium_Basic;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestSelenium14_Quit_Vs_Close {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.get("https://google.com");

        Thread.sleep(10000);

        driver.close();
        //Will only close the current tab but the WebDriver session will still valid

        driver.quit();
        //Will close all the tab and browser as well as close the WebDriver session


    }
}
