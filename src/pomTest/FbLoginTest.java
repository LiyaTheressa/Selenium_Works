package pomTest;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import pomClass.FbLoginPage;

public class FbLoginTest {
	
	WebDriver driver;
	
	@BeforeTest
	public void setUp() {
		driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void testLogin() throws Exception {
		FbLoginPage obj = new FbLoginPage(driver);
		obj.setvalues("xyz@gmail.com", "xyz123");
		obj.login();
		Thread.sleep(3000);	
	}
	
	@AfterTest
	public void tearDown() {
		driver.quit();
	}

}
