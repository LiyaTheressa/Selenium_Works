package jUnitpkg;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alertpgm1 {
	
	ChromeDriver driver;
	
	@Before
	public void setUp() {
		driver = new ChromeDriver();
		driver.get("https://demo.automationtesting.in/Alerts.html");
		driver.manage().window().maximize();
	}
	
	@Test
	public void task1() throws Exception {
		WebElement alertbox1 = driver.findElement(By.xpath("//a[contains(@href, '#OKTab')]"));
		alertbox1.click();
		WebElement alert1 = driver.findElement(By.xpath("//button[contains(@class, 'btn btn-danger')]"));
		alert1.click();
		Thread.sleep(2000);
		//driver.switchTo().alert().accept();
		Alert alrt1 = driver.switchTo().alert();
		alrt1.accept();
	}

	@Test
	public void task2() throws Exception {		
		WebElement alertbox2 = driver.findElement(By.xpath("//a[contains(@href, '#CancelTab')]"));
		alertbox2.click();
		WebElement alert2 = driver.findElement(By.xpath("//button[contains(@class, 'btn btn-primary')]"));
		alert2.click();
		Thread.sleep(2000);
		//driver.switchTo().alert().dismiss();
		Alert alrt2 = driver.switchTo().alert();
		alrt2.dismiss();
	}
	
	@Test
	public void task3() throws Exception {
		WebElement alertbox3 = driver.findElement(By.xpath("//a[contains(@href, '#Textbox')]"));
		alertbox3.click();
		WebElement alert3 = driver.findElement(By.xpath("//button[contains(text(), 'click the button to demonstrate the prompt box')]"));
		alert3.click();
		Thread.sleep(2000);
		//driver.switchTo().alert().accept();
		Alert alrt3 = driver.switchTo().alert();
		alrt3.sendKeys("Liya");
		alrt3.accept();
		Thread.sleep(2000);
	}
	
	@After
	public void tearDown() {
		driver.quit();
	}
	
}

	
