package testNGpkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Paramspgm3 {
	ChromeDriver driver;
	
	@BeforeTest
	public void setUp() {
		driver = new ChromeDriver();
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();
	}
	
	@Parameters({"Username", "Password"})
	
	@Test 
	public void login(String Username, String Password) throws Exception {
		WebElement name = driver.findElement(By.xpath("//input[contains(@id, 'user-name')]"));
		name.sendKeys(Username);
		
		WebElement pass = driver.findElement(By.xpath("//input[contains(@id, 'password')]"));
		pass.sendKeys(Password);
		
		WebElement login = driver.findElement(By.xpath("//input[contains(@id, 'login-button')]"));
		login.click();
		
		Thread.sleep(3000);
	}
	
	@AfterTest
	public void tearDown() {
		driver.quit();
	}

}
