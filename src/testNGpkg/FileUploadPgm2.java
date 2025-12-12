package testNGpkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class FileUploadPgm2 {
	ChromeDriver driver;
	
	@BeforeTest
	public void setUp() {
		driver = new ChromeDriver();
		driver.get("https://www.ilovepdf.com/pdf_to_word");
		driver.manage().window().maximize();
	}
	
	@SuppressWarnings("deprecation")
	@Test
	public void upload() throws Exception {
		WebElement loc = driver.findElement(By.xpath("//*[@id=\"pickfiles\"]"));
		loc.click();
		Thread.sleep(3000);
		
		Runtime.getRuntime().exec("E:\\LIYA Study Testing\\Selenium Works\\AutoIT\\FileUpload.exe");
		Thread.sleep(3000);	
	}
	
	@AfterTest
	public void tearDown() {
		driver.quit();
	}

}
