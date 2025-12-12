package testNGpkg;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Annotationspgm {
	
	@BeforeTest
	public void beforeTestMthd () {
		System.out.println("@BeforeTest Method");
	}
	
	@BeforeMethod
	public void beforMethodMthd() {
		System.out.println("@BeforeMethod Method");
	}
	
	@Test
	public void Mthd1() {
		System.out.println("@Test Method 1");
	}
	
	@Test
	public void Mthd2() {
		System.out.println("@Test Method 2");
	}
	
	@Test
	public void Mthd3() {
		System.out.println("@Test Method 3");
	}
	
	@AfterMethod
	public void afterMethodMthd() {
		System.out.println("@AfterMethod Method");
	}
	
	@AfterTest
	public void afterTestMthd() {
		System.out.println("@AfterTest Method");
	}
	

}
