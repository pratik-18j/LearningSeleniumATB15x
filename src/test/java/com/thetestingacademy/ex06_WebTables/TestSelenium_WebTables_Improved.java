package com.thetestingacademy.ex06_WebTables;

import io.qameta.allure.Description;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import java.util.List;

public class TestSelenium_WebTables_Improved {

    @Test
    @Description("Web table handling")
    public void web_table_handling() throws Exception {
        WebDriver driver = new ChromeDriver();
        driver.get("https://awesomeqa.com/webtable.html");
        driver.manage().window().maximize();

        try {
            List<WebElement> rows = driver.findElements(By.xpath("//table[@id = \"customers\"]/tbody/tr[position()>1]"));

            for(WebElement row : rows){
                List<WebElement> columns = row.findElements(By.tagName("td"));

                for(WebElement cell : columns){
                    System.out.print(cell.getText() + "|");
                }
                System.out.println();

                if(columns.get(1).getText().equals("Helen Bennett")){
                    String Company = columns.get(0).getText();
                    String Contact = columns.get(0).getText();
                    String Country = columns.get(0).getText();

                    System.out.println(Contact + "is in "+ Country + "and working in " + Country);


                }
            }


        }
        finally {
            driver.quit();
        }

    }
}
