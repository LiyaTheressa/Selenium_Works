package testNGpkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class WindowHandlerPgm1 {
	
	WebDriver driver;
	
	@BeforeTest
	public void setUp() {
		driver = new ChromeDriver();
		driver.get("https://demo.automationtesting.in/Windows.html");
		driver.manage().window().maximize();
	}
	
	@Test 
	 public void testwindows() throws Exception {
		String parentWindow = driver.getWindowHandle();
		System.out.println("Title: "+ driver.getTitle());
		
		WebElement clickbtn1 = driver.findElement(By.xpath("//*[@id=\"Tabbed\"]/a/button"));
		clickbtn1.click();
		System.out.println("Title 1: "+ driver.getTitle());
		Thread.sleep(3000);
		
		driver.switchTo().window(parentWindow);
		
		WebElement window2 = driver.findElement(By.xpath("/html/body/div[1]/div/div/div/div[1]/ul/li[2]/a"));
		window2.click();
		WebElement clickbtn2 = driver.findElement(By.xpath("//*[@id=\"Seperate\"]/button"));
		clickbtn2.click();
		System.out.println("Title 2: "+ driver.getTitle());
		Thread.sleep(3000);
		
		driver.switchTo().window(parentWindow);
		
		WebElement window3 = driver.findElement(By.xpath("/html/body/div[1]/div/div/div/div[1]/ul/li[3]/a"));
		window3.click();
		WebElement clickbtn3 = driver.findElement(By.xpath("//*[@id=\"Multiple\"]/button"));
		clickbtn3.click();
		System.out.println("Title 3: "+ driver.getTitle());
		Thread.sleep(3000);	
		
		driver.switchTo().window(parentWindow);
	}
	
	@AfterTest 
	public void tearDown() {
		driver.quit();
	}
	

}
