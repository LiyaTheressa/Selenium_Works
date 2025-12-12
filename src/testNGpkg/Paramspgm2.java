package testNGpkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Paramspgm2 {
	
	ChromeDriver driver;
	
	@BeforeTest()
	public void setUp() {
		driver =  new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
	}
	
	@Parameters({"Username", "Password"})
	
	@Test
	public void login(String Username, String Password) throws Exception {
		System.out.println(Username);
		System.out.println(Password);

		WebElement email = driver.findElement(By.xpath("//input[contains(@id, 'email')]"));
		email.sendKeys(Username);
		
		WebElement pass = driver.findElement(By.xpath("//input[contains(@id, 'pass')]"));
		pass.sendKeys(Password);
		
		WebElement login = driver.findElement(By.xpath("//button[contains(@name, 'login')]"));
		login.click();
		
		Thread.sleep(3000);
	}
	
	@AfterTest()
	public void teardown() {
		driver.quit();
	}

}
