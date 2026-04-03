package com.thetestingacademy.ex01_Selenium;

import org.openqa.selenium.chrome.ChromeDriver;

public class Selenium001 {

    public static void main(String[] args) {


        // Source code here
        //It will be converted into JSON wired protocol | http request | API request
        //Browser driver | Server (application running on a particular prot number)
        //Browser driver -> Real driver

        ChromeDriver driver = new ChromeDriver();
        driver.get("https://app.vwo.com");
    }
}
