package jUnitpkg;

import java.io.File;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class Screenshotpgm2 {
	ChromeDriver driver;
	
	@Before
	public void setUp () {
		driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void screenshot1 () throws Exception {
		File s = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(s, new File("./Screenshots/amazon.png"));
		
		System.out.println("Screenshot taken successfully!!");
		
		JavascriptExecutor js = (JavascriptExecutor)driver;                 
		js.executeScript("scrollBy(0, 2500)");                                 // to scroll down. x,y as co-ordinates
		
		Thread.sleep(3000);
		
		File s1 = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(s1, new File ("./Screenshots/amazon1.png"));
		
		System.out.println("Scroll down screenshot taken successfully!!");	
	}
	
	@After
	public void teardown() {
		driver.quit();
	}

}
