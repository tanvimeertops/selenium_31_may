package com.webdriver;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class EleDynamicWebtable {
public static void main(String[] args) throws InterruptedException {
	System.setProperty("webdriver.edge.driver", 
			"D:\\Selenium\\msedgedriver.exe");
	WebDriver driver=new EdgeDriver();
	driver.manage().window().maximize();
	driver.get("https://demo.guru99.com/test/web-table-element.php");
	Thread.sleep(2000);
	//no of col
	List<WebElement> ncol= driver.findElements(By.xpath("/html[1]/body[1]/div[1]/div[3]/div[1]/table[1]/thead[1]/tr[1]/th"));
	System.out.println("no of col :"+ncol.size());
	
	//no of row
	List<WebElement> nrow=driver.findElements(By.xpath("/html[1]/body[1]/div[1]/div[3]/div[1]/table[1]/tbody[1]/tr"));
	System.out.println("no of row :"+nrow.size());
	
	
	for (int i = 1; i <=nrow.size(); i++) {
		for (int j = 1; j <=ncol.size(); j++) {
		String dataString=	driver.findElement(By.xpath("/html[1]/body[1]/div[1]/div[3]/div[1]/table[1]/tbody[1]/tr["+i+"]/td["+j+"]")).getText();
		System.out.print("   |    "+dataString);
		
		}
		Thread.sleep(1000);
		System.out.println();
	}
}
}
