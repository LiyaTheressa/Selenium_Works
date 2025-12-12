package testNGpkg;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class DatePickerPgm2 {
	
	ChromeDriver driver;
	
	@BeforeTest
	public void setUp() {
		driver = new ChromeDriver();
		driver.get("https://www.redbus.in/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void datePicker1() throws Exception {
		driver.findElement(By.xpath("//*[@id=\"root\"]/main/div/div/search/div/div/div/div[1]/div[3]")).click();
		
		datepickermthd1("December 2025", "25");
	}

	private void datepickermthd1(String expMonth, String expDate) throws Exception {
		
		while(true) {
			String currentMonth = driver.findElement(By.xpath("//*[@id=\"root\"]/main/div/div/search/div/div/div/div[1]/div[3]/div[3]/div[2]/div/div/div/p[1]")).getText();
			System.out.println("Current Month: "+currentMonth);
			
			if(currentMonth.equals(expMonth)) {
				break;
			}
			else {
				driver.findElement(By.xpath("//*[@id=\"root\"]/main/div/div/search/div/div/div/div[1]/div[3]/div[3]/div[2]/div/div/i[2]")).click();
			}
		}
		
		List<WebElement> date = driver.findElements(By.xpath("//*[@id=\"root\"]/main/div/div/search/div/div/div/div[1]/div[3]/div[3]/div[2]/div/ul/li/div/div"));
		
		for (WebElement d:date) {
			String dateText = d.getText();
			
			if (dateText.equals(expDate)) {
				d.click();
				System.out.println("Date Selected");
				break;
			}
		}
		Thread.sleep(3000);
	}
	@AfterTest
	public void tearDown() {
		driver.quit();
	}

}
