package jUnitpkg;

//import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locators {
	
	ChromeDriver driver;
	
	@Before
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void login() {
		
	   // driver.findElement(By.id("email")).sendKeys("abc@gmail.com");
	   // driver.findElement(By.id("pass")).sendKeys("abc123");
	   // driver.findElement(By.name("login")).click();
		
		WebElement email=driver.findElement(By.id("email"));
		email.sendKeys("abc@gmail.com");
		
		WebElement password=driver.findElement(By.id("pass"));
		password.sendKeys("abc123");
		
		WebElement login=driver.findElement(By.name("login"));       // value of id is changing		
		login.click();				
	}
	
//	@After
//	public void tearDown() {
//		driver.quit();
//	}
	

}
