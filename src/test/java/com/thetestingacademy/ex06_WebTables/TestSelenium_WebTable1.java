package com.thetestingacademy.ex06_WebTables;

import io.qameta.allure.Description;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import java.util.List;

public class TestSelenium_WebTable1 {
    @Test
    @Description("handling table with complex table")
    public void handle_webtable() throws Exception{
        WebDriver driver = new ChromeDriver();
        driver.get("https://awesomeqa.com/webtable1.html");
        driver.manage().window().maximize();

        try{
            List<WebElement> rows = driver.findElements(By.xpath("//table[@summary='Sample Table']/tbody/tr"));

            for(WebElement row : rows){
                List<WebElement> columns = row.findElements(By.tagName("td"));

                for(WebElement cell : columns){
                    System.out.println(cell.getText());
                }

            }
        }
        finally {
            driver.quit();
        }
    }
}
