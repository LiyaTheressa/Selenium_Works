package testNGpkg;

import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class RobotClassPgm {
	ChromeDriver driver;
	
	@BeforeTest
	public void setUp() {
		driver = new ChromeDriver();
		driver.get("https://www.ilovepdf.com/word_to_pdf");
		driver.manage().window().maximize();
	}
	
	@Test
	public void robotpgm() throws Exception {
		WebElement slct = driver.findElement(By.xpath("//*[@id=\"pickfiles\"]"));
		slct.click();
		fileUpload("E:\\LIYA Study Testing\\ParaBank_Test_Case_Report.docx");
	}

	public void fileUpload(String path) throws Exception {
		
		//set/store the file path into the clipboard
		
		StringSelection strSelection = new StringSelection(path);
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(strSelection, null);
		
		Robot rob = new Robot();
		
		rob.delay(3000);
		
		rob.keyPress(KeyEvent.VK_CONTROL);
		rob.keyPress(KeyEvent.VK_V);
		
		rob.keyRelease(KeyEvent.VK_V);
		rob.keyRelease(KeyEvent.VK_CONTROL);
		
		rob.keyPress(KeyEvent.VK_ENTER);
		rob.keyRelease(KeyEvent.VK_ENTER);		
	}

	@AfterTest
	public void tearDown () {
		driver.quit();
	}
}
