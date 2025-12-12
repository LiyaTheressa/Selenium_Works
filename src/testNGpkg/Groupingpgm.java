package testNGpkg;

import org.testng.annotations.Test;

public class Groupingpgm {
	
	@Test(priority=3, groups="sanity")
	public void test1 () {
		System.out.println("Test 1 Method");
	}
	
	@Test(priority=2, groups="sanity")
	public void test2 () {
		System.out.println("Test 2 Method");
	}
	
	@Test(priority=1, groups="smoke")
	public void test3 () {
		System.out.println("Test 3 Method");
	}

}
