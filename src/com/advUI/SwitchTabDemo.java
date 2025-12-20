package com.advUI;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SwitchTabDemo {
public static void main(String[] args) throws InterruptedException {
	System.setProperty("webdriver.chrome.driver",
			"D:\\Selenium\\chromedriver-win64\\chromedriver.exe");
	WebDriver driver=new ChromeDriver();
	driver.get("https://demo.guru99.com/popup.php");
	Thread.sleep(2000);
	String tab1= driver.getWindowHandle();
	System.out.println(tab1);
	Thread.sleep(2000);
	driver.findElement(By.partialLinkText("Here")).click();
	Set<String> all_w= driver.getWindowHandles();
	Iterator<String> i1=all_w.iterator();
	while (i1.hasNext()) {
		System.out.println(i1.next());
		String child_w= i1.next();
		if(!child_w.equals(tab1)) {
			driver.switchTo().window(child_w);
			Thread.sleep(2000);
			driver.findElement(By.name("emailid")).sendKeys("t@gmail.com");
			Thread.sleep(2000);
			driver.findElement(By.name("btnLogin")).click();
			Thread.sleep(2000);
			driver.close();
		}
		
	}
	driver.switchTo().window(tab1);
	Thread.sleep(2000);
	driver.close();
}
}
