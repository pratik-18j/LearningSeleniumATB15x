package com.thetestingacademy.task;

import io.qameta.allure.Description;
import io.qameta.allure.Owner;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import java.util.List;

public class T02_TTA_Bank_27Feb {


    @Owner("Pratik")
    @Severity(SeverityLevel.BLOCKER)
    @Description("Verify the fund transfer via TTA bank")
    @Test
    public void test_TTA_Bank_FundTransfer() throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://tta-bank-digital-973242068062.us-west1.run.app/");
        driver.manage().window().maximize();
        Thread.sleep(2500);

        WebElement signup = driver.findElement(By.xpath("//button[normalize-space()='Sign Up']"));
        signup.click();

        WebElement full_name = driver.findElement(By.xpath("//input[contains(@placeholder,'John')]"));
        full_name.sendKeys("John Doe");

        WebElement email_add = driver.findElement(By.xpath("//input[contains(@class,'block w-full rounded-lg border') and @type=\"email\"]"));
        email_add.sendKeys("johnd@admin.com");

        WebElement pass = driver.findElement(By.xpath("//input[@type='password']"));
        pass.sendKeys("admin123");

        WebElement create_account = driver.findElement(By.xpath("//button[@type='submit']"));
        create_account.click();

        Thread.sleep(2500);

        List<WebElement> transfer_fun = driver.findElements(By.xpath("//button[contains(@class,'flex')]"));
        transfer_fun.get(1).click();


        WebElement amount = driver.findElement(By.xpath("//input[@type='number']"));
        amount.sendKeys("5000");

        Thread.sleep(2000);
        WebElement note = driver.findElement(By.xpath("//input[contains(@placeholder,'Rent for')]"));
        note.sendKeys("Rent");

        Thread.sleep(1500);
        WebElement continue_button = driver.findElement(By.xpath("//button[normalize-space() = 'Continue']"));
        continue_button.click();

        WebElement confirm = driver.findElement(By.xpath("//button[normalize-space() = 'Confirm Transfer']"));
        confirm.click();


        WebElement dashboard = driver.findElement(By.xpath("//*[name()='svg' and contains(@class,'lucide-layout-dashboard')]"));
        dashboard.click();

    }

}
