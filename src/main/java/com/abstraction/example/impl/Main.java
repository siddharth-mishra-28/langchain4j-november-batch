package com.abstraction.example.impl;

import com.abstraction.example.domain.NewConnection;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Main {
    public static void main(String[] args) {
        AppleIphone iphone = new AppleIphone();
        NewConnection connection = new SamsungGalaxy();
        connection.getActiveFrequency();

        WebDriver driver = new SidBrowser();
        driver.get("https://www.google.com");
        // MORE CODE
    }
}
