package com.thetestingacademy.ex06_WebTables;

import io.qameta.allure.Description;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;


public class TestSelenium_WebTables {

    @Test
    @Description("Test case description")
    public void test_webElement_table_data() throws Exception{
        WebDriver driver = new ChromeDriver();
        driver.get("https://awesomeqa.com/webtable.html");
        driver.manage().window().maximize();

        //Here we are creating the multiple strings so that we can create the dynamic Xpath string
        String first_part = "//table[@id = \"customers\"]/tbody/tr[";
        String second_part = "]/td[";
        String third_part = "]";

        int rows = driver.findElements(By.xpath("//table[@id = \"customers\"]/tbody/tr")).size();
        int columns = driver.findElements(By.xpath("//table[@id = \"customers\"]/tbody/tr[2]/td")).size();

        for (int row = 2 ;row <= rows; row++){
            for(int col = 1; col <= columns; col++) {
                String dynamic_path = first_part + row + second_part + col + third_part;
                String table_data = driver.findElement(By.xpath(dynamic_path)).getText();
                System.out.println(table_data);


                if (table_data.contains("Helen Bennett")) {
                    String country_path = dynamic_path + "/following-sibling::td";
                    String country = driver.findElement(By.xpath(country_path)).getText();
                    String company_path = dynamic_path + "/preceding-sibling::td";
                    String company = driver.findElement(By.xpath(company_path)).getText();
                    System.out.println("Helen Bennett Is in " + country + "and working in " + company);

                }

            }

            }

        }

}
