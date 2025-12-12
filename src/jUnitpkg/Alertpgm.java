package jUnitpkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alertpgm {

	ChromeDriver driver;
	
	@Before
	public void setUp() {
		driver = new ChromeDriver();
		driver.get("file:///E:/LIYA%20Study%20Testing/Selenium%20Works/Alert.html");
		driver.manage().window().maximize();
	}
	
	@Test
	public void alertbox() throws Exception {
		
		WebElement alertbox=driver.findElement(By.xpath("/html/body/input[1]"));
		alertbox.click();
		Thread.sleep(2000); 
		//driver.switchTo().alert().accept();
		
		Alert alrt =driver.switchTo().alert();
		String text = alrt.getText();
		System.out.println("Alert Text= "+ text);
		alrt.accept();
		
		
		driver.findElement(By.xpath("/html/body/input[2]")).sendKeys("Liya");
		driver.findElement(By.xpath("/html/body/input[3]")).sendKeys("Augustine");
		driver.findElement(By.xpath("/html/body/input[4]")).click();		
	}
}
