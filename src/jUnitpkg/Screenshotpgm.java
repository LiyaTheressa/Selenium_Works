package jUnitpkg;

import java.io.File;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class Screenshotpgm {
	ChromeDriver driver;
	
	@Before
	public void setUp() {
		driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void scrnsht() throws Exception   {
	File s = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
	FileHandler.copy(s, new File("E:\\LIYA Study Testing\\Selenium Works\\Screenshot\\screenshot.png"));		
	
	WebElement login = driver.findElement(By.xpath("//button[contains(@name, 'login')]"));
	File s1 = login.getScreenshotAs(OutputType.FILE);
	FileHandler.copy(s1, new File( "E:\\LIYA Study Testing\\Selenium Works\\Screenshot\\buttonscreenshot.png"));
	}
	
	@After
	public void tearDown() {
		driver.quit();
	}
}
