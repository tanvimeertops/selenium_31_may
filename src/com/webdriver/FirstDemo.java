package com.webdriver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class FirstDemo {
public static void main(String[] args) throws InterruptedException {
	//to set a browser
	System.setProperty("webdriver.edge.driver", 
			"D:\\Selenium\\msedgedriver.exe");
	
	
	//to open empty browser
	WebDriver driver=new EdgeDriver();
	//to open in maximise mode
	driver.manage().window().maximize();
	//to open a website
	driver.get("https://www.saucedemo.com/");
	Thread.sleep(5000);
	System.out.println(driver.getCurrentUrl()); 
	System.out.println(driver.getTitle());
	//to close
//	driver.close();//to close any tab
	//to quit
	driver.quit();//to close whole browser
}
}
