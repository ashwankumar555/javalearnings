package com.example.my_first_maven_project;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class LaunchEdge {
    public static void main(String[] args) {
        // Automatically set up the Edge WebDriver
        WebDriverManager.edgedriver().setup();

        // Initialize the EdgeDriver
        WebDriver driver = new EdgeDriver();

        // Open a website
        //driver.get("https://www.google.com");
        // Maximize the browser window
        driver.manage().window().maximize();

        // Perform any other actions as needed

        // Close the browser
        driver.quit();
    }
}
