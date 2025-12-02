package com.webdriver;
/*
 * CSS ID:
 * tagname#id
 */

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class LocCSSID {
public static void main(String[] args) throws InterruptedException {
	System.setProperty("webdriver.edge.driver", 
			"D:\\Selenium\\msedgedriver.exe");
	WebDriver driver=new EdgeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.facebook.com/");
	Thread.sleep(2000);
	driver.findElement(By.cssSelector("input#email")).sendKeys("123");
	Thread.sleep(2000);
	driver.findElement(By.cssSelector("input#pass")).sendKeys("2323232");
	Thread.sleep(2000);
	driver.findElement(By.cssSelector("button#u_0_5_JH")).click();
	
	
}
}
