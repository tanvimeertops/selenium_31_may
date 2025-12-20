package com.webdriver;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class LocXPath {
public static void main(String[] args) throws InterruptedException {
	System.setProperty("webdriver.edge.driver", 
			"D:\\Selenium\\msedgedriver.exe");
	WebDriver driver=new EdgeDriver();
	driver.manage().window().maximize();
	driver.get("file:///D:\\eclipse projects\\Selenium_31_may\\src\\com\\webdriver\\index1.html");
	Thread.sleep(2000);
	driver.findElement(By.xpath("/html/body/a")).click();
	Thread.sleep(2000);
	driver.close();
}
}
