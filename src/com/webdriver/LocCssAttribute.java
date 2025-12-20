package com.webdriver;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

/*
 * tagname[atrr_name='attr_val']
 */
public class LocCssAttribute {
public static void main(String[] args) throws InterruptedException {
	System.setProperty("webdriver.edge.driver", 
			"D:\\Selenium\\msedgedriver.exe");
	WebDriver driver=new EdgeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.facebook.com/");
	Thread.sleep(2000);
	driver.findElement(By.cssSelector("input[data-testid='royal-email']"))
	.sendKeys("343sdf");
	Thread.sleep(2000);
	driver.findElement(By.cssSelector("input[placeholder='Password']"))
	.sendKeys("dfdfdsf");
	Thread.sleep(2000);
	driver.findElement(By.cssSelector("button[type='submit']")).click();
	
	
	
	
	
	
}
}
