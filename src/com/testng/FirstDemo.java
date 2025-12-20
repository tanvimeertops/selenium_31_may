package com.testng;

import static org.testng.Assert.fail;

import org.testng.SkipException;
import org.testng.annotations.Test;

public class FirstDemo {

	@Test
	public void test() {
		System.out.println("This test is pass");
	}
	
	@Test
	public void Failtest() {
		System.out.println("This test is fail");
		fail();
	}
	
	@Test
	public void skipTest() {
		System.out.println("this test skipped");
		throw new SkipException("self failed");
	}
}
