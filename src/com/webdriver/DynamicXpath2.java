package com.webdriver;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class DynamicXpath2 {
public static void main(String[] args) throws InterruptedException {
	System.setProperty("webdriver.edge.driver", 
			"D:\\Selenium\\msedgedriver.exe");
	WebDriver driver=new EdgeDriver();
	driver.manage().window().maximize();
	driver.get("https://demo.guru99.com/test/selenium-xpath.html");
	Thread.sleep(2000);
	// //tagname[@attr_name='attr_value']
	driver.findElement(By.xpath("//input[@name='uid']")).sendKeys("123");
	Thread.sleep(2000);
	////input[@name='password']
	driver.findElement(By.xpath("//input[@name='password']")).sendKeys("abc");
	// id attribute is not available for this element
	
	
}
}
