package com.thetestingacademy.task;

import io.qameta.allure.Description;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

public class T03_a_OrangeHRM_Table_improved_2Mar {
    @Test
    @Description("Indentifying the Terminated emplyee in better way")
    public void orangehrm_table_imporved() throws Exception{
        WebDriver driver = new ChromeDriver();
        driver.get("https://awesomeqa.com/hr/web/index.php/auth/login");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        WebElement user_name = driver.findElement(By.xpath("//input[@name='username']"));
        user_name.sendKeys("admin");

        WebElement password = driver.findElement(By.xpath("//input[@type=\"password\"]"));
        password.sendKeys("Hacker@4321");

        WebElement button = driver.findElement(By.xpath("//button[@type='submit']"));
        button.click();

        List<WebElement> headers = driver.findElements(By.xpath("//div[@role=\"columnheader\"]"));

        int headar_index = -1;
        for(int i = 0; i < headers.size(); i++){
            if(headers.get(i).getText().equalsIgnoreCase("Employment Status")){
                headar_index = i;
            }
        }

        if(headar_index == -1){
            System.out.println("Employee status column is not found");
        }

        List<WebElement> rows = driver.findElements(By.xpath("//div[@class=\"oxd-table-card\"]"));
        for (WebElement row : rows){
            List<WebElement> columns = row.findElements(By.xpath(".//div[@role=\"cell\"]"));

            if(columns.get(headar_index).getText().equalsIgnoreCase("Terminated")){
                WebElement delete_button = row.findElement(By.xpath(".//i[@class='oxd-icon bi-trash']"));
                delete_button.click();
            }

        }

    }
}
