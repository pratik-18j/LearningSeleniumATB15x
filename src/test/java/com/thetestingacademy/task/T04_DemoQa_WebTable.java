package com.thetestingacademy.task;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.List;

public class T04_DemoQa_WebTable {
    WebDriver driver;

    public void add_user(String firstname,String lastname, Integer age,String email, Integer salary, String department ){
        driver.findElement(By.xpath("//input[@placeholder = 'First Name']")).sendKeys(firstname);
        driver.findElement(By.id("lastName")).sendKeys(lastname);
        driver.findElement(By.id("userEmail")).sendKeys(email);
        driver.findElement(By.id("age")).sendKeys(age.toString());
        driver.findElement(By.id("salary")).sendKeys(salary.toString());
        driver.findElement(By.id("department")).sendKeys(department);
        driver.findElement(By.id("submit")).click();
    }

    public void webtable_handling() throws Exception{

        driver = new ChromeDriver();
        driver.get("https://demoqa.com/webtables");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));


        WebElement add_button = driver.findElement(By.id("addNewRecordButton"));
        WebElement submit = driver.findElement(By.id("submit"));

        /*User-1*/
        add_button.click();
        add_user("Krisha", "Emblen",	34, "kemblen0@yale.edu",	7000,	"Sales");
        submit.click();
        Thread.sleep(5000);

        /*User-2*/
        add_button.click();
        add_user("Margarete", "Wakenshaw",	54, "mwakenshaw1@yale.edu",	4500,	"Support");
        submit.click();
        Thread.sleep(5000);


        /*User-3*/
        add_button.click();
        add_user("Nananne", "McCrory",	23, "nmccrory2@weibo.com",	5000,	"Product Management");
        submit.click();
        Thread.sleep(5000);


        /*User-4*/
        add_button.click();
        add_user("Doro", "Pucker",	29, "dpucker4@bloomberg.com",	8000,	"Legal");
        submit.click();
        Thread.sleep(5000);


        /*User-5*/
        add_button.click();
        add_user("Brooks", "Enoch",	41, "benoch3@mac.com",	23000,	"Business Development");
        submit.click();
        Thread.sleep(5000);


        //Checking for the Department column
        Integer table_header = -1;
        List<WebElement> headers = driver.findElements(By.xpath("//table[@class=\"-striped -highlight table table-striped table-bordered table-hover\"]//thead//tr//th"));
        for(int i = 0; i < headers.size(); i++){
            if(headers.get(i).getText().equalsIgnoreCase("Department")){
                table_header = i;
            }
        }

        //Safety check
        if(table_header == -1){
            System.out.println("Department column does not exists!");
        }

        List<WebElement> rows = driver.findElements(By.xpath("//table[@class=\"-striped -highlight table table-striped table-bordered table-hover\"]//tbody//tr"));

        for(WebElement row : rows){
            List<WebElement> column = row.findElements(By.xpath("//table[@class=\"-striped -highlight table table-striped table-bordered table-hover\"]//tbody//tr"));
                if(column.get(table_header).getText().equalsIgnoreCase("Legal")){
                    WebElement delete_record = row.findElement(By.xpath("//div[@class=\"action-buttons\"]/span[@title=\"Delete\"]"));
                    delete_record.click();
                }
            }


    }
}
