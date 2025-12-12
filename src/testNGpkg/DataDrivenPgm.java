package testNGpkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;



public class DataDrivenPgm {
	ChromeDriver driver;
	
	@BeforeTest
	public void setUp() {
		driver = new ChromeDriver();
		driver.get("https://practicetestautomation.com/practice-test-login/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void login() {
		WebElement username = driver.findElement(By.xpath("//*[@id=\"username\"]"));
		username.sendKeys("student");
		WebElement password = driver.findElement(By.xpath("//*[@id=\"password\"]"));
		password.sendKeys("Password123");
		WebElement submit = driver.findElement(By.xpath("//*[@id=\"submit\"]"));
		submit.click();
		
		String expUrl = "https://practicetestautomation.com/logged-in-successfully/";
		String actUrl = driver.getCurrentUrl();
		
//		if (expUrl.equals(actUrl)) {
//			System.out.println("Login Successful");
//		}
//		else {
//			System.out.println("Login failed");
//		}
		
		Assert.assertEquals(expUrl, actUrl);
		System.out.println("Login Successful");
	}
	
	@AfterTest
	public void tesrDown() {
		driver.quit();
	}

} 
