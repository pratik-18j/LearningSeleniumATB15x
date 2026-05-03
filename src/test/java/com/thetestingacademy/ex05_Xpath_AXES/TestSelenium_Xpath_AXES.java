package com.thetestingacademy.ex05_Xpath_AXES;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class TestSelenium_Xpath_AXES {
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.get("https://awesomeqa.com/xpath/");
        driver.manage().window().maximize();

        List<WebElement> elements = driver.findElements(By.xpath("//div[@class = \"Tiger\"]/ancestor::div[4]"));
        elements.get(3).click();

    }
}
