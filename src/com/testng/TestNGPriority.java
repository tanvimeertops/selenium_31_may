package com.testng;

import org.testng.annotations.Test;

public class TestNGPriority {
	@Test(priority = 0)
public void test() {
	System.out.println("This is test");
}
	@Test(priority = 2)
public void best() {
	System.out.println("This is best");
}
	@Test(priority = 3)
public void nest() {
	System.out.println("This is nest");
}
	@Test(priority = 1)
public void rest() {
	System.out.println("This is rest");
}
}
