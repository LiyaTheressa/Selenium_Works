package testNGpkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Groupingpgm2 {
	
	ChromeDriver driver;
	
	@BeforeTest(alwaysRun=true)
	public void setUp() {
		System.out.println("@BeforeTest Method");
		driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
	}
	
	@Test(priority=1, groups="verify")
	public void urlVerify() {
		System.out.println("URL Verification Method");
		String url = driver.getCurrentUrl();
		System.out.println(url);
	}
	
	@Test(priority=2, groups="validation")
	public void titleVerify() {
		System.out.println("Title Validation Method");
		String title = driver.getTitle();
		System.out.println(title);
	}
	
	@Test(priority=3, groups= {"logingroup", "verify"})
	public void login() {
		System.out.println("Login Method");
		WebElement email=driver.findElement(By.xpath("//input[@id='email']"));
		email.sendKeys("abc@gmail.com");
		
		WebElement password=driver.findElement(By.xpath("//input[@id='pass']"));
		password.sendKeys("abc123");
		
		WebElement login=driver.findElement(By.xpath("//button[@name='login']"));
		login.click();
	}
	
	@AfterTest(alwaysRun=true)
	public void teardown() {
		System.out.println("@AfterTest Method");
		driver.quit();
	}
	

}
