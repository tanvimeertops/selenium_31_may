package com.testng;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TestNGAllAnnotation {

	@BeforeClass
	public  void beforeClass() {
		System.out.println("before class");
	}
	@BeforeMethod
	public void before() {
		System.out.println("before method");
	}
	@Test
	public void test1() {
		System.out.println("This is test 1");
	}
	@Test
	public void test2() {
		System.out.println("This is test 2");
	}
	
	@AfterMethod
	public void after() {
		System.out.println("after every method");
	}
	
	@AfterClass
	public static void afterClass() {
		System.out.println("After every class");
	}
}
