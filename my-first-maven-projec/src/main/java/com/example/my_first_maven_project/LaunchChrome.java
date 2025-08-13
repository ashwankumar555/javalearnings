package com.example.my_first_maven_project;

import io.github.bonigarcia.wdm.WebDriverManager;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LaunchChrome {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://rahulshettyacademy.com/");
        System.out.println("Connected successfully");
        driver.findElement(By.className("register-btn")).click();
        Thread.sleep(10);
        driver.findElement(By.id("email")).sendKeys("ashwinkumarganji@gmail.com");
        driver.findElement(By.cssSelector("button#otp-login-btn")).click();
        Thread.sleep(1000);
        driver.findElement(By.cssSelector("input[aria-label='OTP Code digit 1']")).sendKeys("1");
        driver.findElement(By.cssSelector("input[aria-label='OTP Code digit 2']")).sendKeys("2");
        driver.findElement(By.cssSelector("input[aria-label='OTP Code digit 3']")).sendKeys("3");
        driver.findElement(By.cssSelector("input[aria-label='OTP Code digit 4']")).sendKeys("4");
        driver.findElement(By.cssSelector("input[aria-label='OTP Code digit 5']")).sendKeys("5");
        driver.findElement(By.cssSelector("input[aria-label='OTP Code digit 6']")).sendKeys("6");
        driver.findElement(By.cssSelector("button[data-test='btn-code']")).click();
        Thread.sleep(100);
        driver.findElement(By.linkText("Log in with password instead")).click();
        Thread.sleep(100);
        driver.findElement(By.xpath("//input[@id='email']")).sendKeys("ashwankumar555@gmail.com");
        driver.findElement(By.xpath("//input[@id='password']")).sendKeys("Star@12345");
        driver.findElement(By.xpath("//input[@data-testid='login-button']")).click();
        System.out.println(driver.findElement(By.xpath("//div/h3")).getText());
        Thread.sleep(100);
        driver.findElement(By.xpath("//div/div/input")).sendKeys("Star@12345");
        //driver.quit();
    }
}
