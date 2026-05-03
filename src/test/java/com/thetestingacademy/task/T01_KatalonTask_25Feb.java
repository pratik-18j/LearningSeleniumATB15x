package com.thetestingacademy.task;

import io.qameta.allure.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class T01_KatalonTask_25Feb {

    @Owner("Pratik")      //Owner of the test case
    @Severity(SeverityLevel.BLOCKER)
    @TmsLink("https://bugz.attlasian.net.browse.BUG-18")    //Test case where it is linked to
    @Description("Verify the correct url is open while making the appointment")
    @Test
    public void katalon_book_appointment() throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://katalon-demo-cura.herokuapp.com/");
        driver.manage().window().maximize();

        WebElement make_appointment = driver.findElement(By.id("btn-make-appointment"));
        make_appointment.click();

        WebElement user_email = driver.findElement(By.id("txt-username"));
        user_email.sendKeys("John Doe");

        WebElement user_pass = driver.findElement(By.name("password"));
        user_pass.sendKeys("ThisIsNotAPassword");

        WebElement login_button = driver.findElement(By.id("btn-login"));
        login_button.click();


        Thread.sleep(3500);
        WebElement appointment_title = driver.findElement(By.tagName("h2"));
        Assert.assertEquals(appointment_title.getText(),"Make Appointment");

    }
}
