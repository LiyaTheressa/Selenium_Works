package testNGpkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class FileUploadpgm1 {
	ChromeDriver driver;
	
	@BeforeTest
	public void setUp() {
		driver = new ChromeDriver();
		driver.get("https://demo.guru99.com/test/upload/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void fileUpload1 () {
		WebElement loc = driver.findElement(By.xpath("//*[@id=\"uploadfile_0\"]"));
		loc.sendKeys("E:\\LIYA Study Testing\\ParaBank_Test_Case_Report.docx");
	}
	
	@AfterTest
	public void tearDown() {
		driver.quit();
	}

}
