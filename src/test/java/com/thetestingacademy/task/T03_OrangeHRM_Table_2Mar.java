package com.thetestingacademy.task;

import io.qameta.allure.Description;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

public class T03_OrangeHRM_Table_2Mar {
    @Test
    @Description("Handling the Orange HRM table")

    public void orangehrm_table() throws Exception{
        WebDriver driver = new ChromeDriver();
        driver.get("https://awesomeqa.com/hr/web/index.php/auth/login");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(8));

        WebElement user_name = driver.findElement(By.xpath("//input[@name='username']"));
        user_name.sendKeys("admin");

        WebElement password = driver.findElement(By.xpath("//input[@type=\"password\"]"));
        password.sendKeys("Hacker@4321");

            WebElement button = driver.findElement(By.xpath("//button[@type='submit']"));
            button.click();

            List<WebElement> rows = driver.findElements(By.xpath("//div[@class=\"oxd-table-card\"]"));
            for (WebElement row : rows) {
                List<WebElement> column = row.findElements(By.xpath(".//div[@role = 'cell']"));
                if (column.get(5).getText().equals("Terminated")) {
                    WebElement delete_icon = row.findElement(By.xpath("//i[@class = 'oxd-icon bi-trash']"));
                    delete_icon.click();
                    break;
                }
            }
    }
}

/*
The problem with the above table is that if the table schema is changed it may throw an error since we have handled the
column by hardcoding the index value.
*/

