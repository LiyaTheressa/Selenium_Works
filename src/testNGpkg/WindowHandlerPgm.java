package testNGpkg;

import java.util.ArrayList;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class WindowHandlerPgm {
	
	WebDriver driver;
	
	@BeforeTest
	public void setUp() {
		driver = new ChromeDriver();
		driver.get("https://www.google.com/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void test() throws Exception {
		String parentwindow = driver.getWindowHandle();    //details of parent window (single window)
		System.out.println("Title: "+ driver.getTitle());
		
		//driver.s
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("https://www.facebook.com/");
		System.out.println(driver.getTitle());
		
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("https://www.ebay.com/");
		System.out.println(driver.getTitle());
		
		ArrayList<String> windowdetails = new ArrayList<>(driver.getWindowHandles());
		driver.switchTo().window(windowdetails.get(1));
		System.out.println(driver.getTitle());
		Thread.sleep(3000);
		
		driver.switchTo().window(parentwindow);
		Thread.sleep(3000);
	}
	
	@AfterTest
	public void ends() {
		driver.quit();
	}

}
