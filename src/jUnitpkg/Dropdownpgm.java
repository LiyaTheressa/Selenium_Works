package jUnitpkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Dropdownpgm {
	ChromeDriver driver;
	
	@Before
	public void setUp() {
		driver = new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		driver.manage().window().maximize();	
	}
	
	@Test
	public void task1() {
		WebElement date = driver.findElement(By.xpath("//select[contains(@class, 'day')]"));
		Select obj1 = new Select(date);
		obj1.selectByIndex(13);
		
		WebElement month = driver.findElement(By.xpath("//select[contains(@class, 'middle month')]"));
		Select obj2 = new Select(month);
		obj2.selectByValue("08");
		
		WebElement year = driver.findElement(By.xpath("//select[contains(@class, 'year')]"));
		Select obj3 = new Select(year);
		obj3.selectByContainsVisibleText("1997");
		
	}

}
