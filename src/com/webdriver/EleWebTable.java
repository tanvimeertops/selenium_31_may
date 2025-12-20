package com.webdriver;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class EleWebTable {
public static void main(String[] args) throws InterruptedException {
	System.setProperty("webdriver.edge.driver", 
			"D:\\Selenium\\msedgedriver.exe");
	WebDriver driver=new EdgeDriver();
	driver.manage().window().maximize();
	driver.get("file:///D:\\eclipse projects\\Selenium_31_may\\src\\com\\webdriver\\index2.html");
	Thread.sleep(2000);
	String data=null;
	for (int i = 2; i <5; i++) {
		for (int j = 1; j <=4; j++) {
		data=driver.findElement(By.xpath("/html/body/table/tbody/"
				+ "tr["+i+"]/td["+j+"]")).getText();
		System.out.print("   |   "+data);
		
	
		}
		Thread.sleep(1000);
		System.out.println();
	}
	
}
}
