package testNGpkg;


import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class DatePickerPgm1 {
	ChromeDriver driver;
	
	@BeforeTest
	public void setUp() {
		driver = new ChromeDriver();
		driver.get("https://demo.automationtesting.in/Datepicker.html");
		driver.manage().window().maximize();
	}
	
	@Test
	public void datepicker() throws Exception {
		WebElement loc = driver.findElement(By.xpath("//*[@id=\"datepicker1\"]"));
		loc.click();
		
		datepickermthd("August 2026", "13");
			
	}

	private void datepickermthd(String expMonth, String expDate) throws Exception {
		
		while(true) {
			String currentMonth = driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/div/div")).getText();
			System.out.println("Month: "+currentMonth);
			
			if(currentMonth.equals(expMonth)) {
				break;
			}
			else {
				driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/div/a[2]")).click();
			}
		}
		
		List<WebElement> date = driver.findElements(By.xpath("//*[@id=\"ui-datepicker-div\"]/table/tbody/tr/td/a"));
		
		for (WebElement d: date) {
			String dateText = d.getText();
			
			if (dateText.equals(expDate)) {
				d.click();
				System.out.println("Dtae Selected");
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
