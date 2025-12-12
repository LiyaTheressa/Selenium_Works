package jUnitpkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpathpgm {
	
	ChromeDriver driver;
	
	@Before
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void login() {
		WebElement email=driver.findElement(By.xpath("//input[@id='email']"));
		email.sendKeys("abc@gmail.com");
		
		WebElement password=driver.findElement(By.xpath("//input[@id='pass']"));
		password.sendKeys("abc123");
		
		WebElement login=driver.findElement(By.xpath("//button[@name='login']"));
		login.click();
	}
	
//  @After
//  public void main tearDown() {
//	driver.quit();
//	}

}
