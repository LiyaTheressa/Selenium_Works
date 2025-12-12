package testNGpkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class CrossBrowserPgm {
	
	WebDriver driver;
	
	@Parameters("browser")
	
	@BeforeTest
	public void setUp(String browser) {
		if (browser.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();
			System.out.println("Chrome loaded successfully");
		}
		else {
			driver = new EdgeDriver();
			System.out.println("Edge loaded successfully");		
		}		
	}
	
	@Test
	public void fb () {
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		
	}
	
	@AfterTest
	public void tearDown() {
		driver.quit();
		
	}

}
