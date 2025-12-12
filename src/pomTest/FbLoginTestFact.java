package pomTest;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import pomClass.FbLoginPageFact;

public class FbLoginTestFact {
	
WebDriver driver;
	
	@BeforeTest
	public void setUp() {
		driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void testLogin() throws Exception {
		FbLoginPageFact obj = new FbLoginPageFact(driver);
		obj.loginMthd("lmn@gmail.com", "xyz123");
		Thread.sleep(3000);	
	}
	
	@AfterTest
	public void tearDown() {
		driver.quit();
	}

}
