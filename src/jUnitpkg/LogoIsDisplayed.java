package jUnitpkg;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LogoIsDisplayed {
	
	ChromeDriver driver;
	
	@Before
	public void setUp() {
		driver = new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		driver.manage().window().maximize();		
	}
	
	@Test
	public void logonthd() {
		WebElement logo = driver.findElement(By.xpath("//img[contains(@title, 'Rediffmail')]"));
		System.out.println("Logo is Displayed: " +logo.isDisplayed());
		
		// boolean a =logo.isDisplayed();
		// System.out.println(a);		
	}
	
	@Test
	public void radiomthd() {
		WebElement button = driver.findElement(By.xpath("//input[contains(@value, 'f')]"));
		button.click();
		System.out.println("Radio Button is Selected: "+button.isSelected());
		
		// boolean b = button.isSelected();
		// System.out.println(b);
	}
		
	@Test
	public void checkboxnthd() {
		WebElement checkbox = driver.findElement(By.xpath("//input[contains(@class, 'nomargin')]"));
		checkbox.click();
		System.out.println("Checkbox is Selected: "+checkbox.isSelected());
		
		// boolean c = checkbox.isSelected();
		// System.out.println(c);
	}
	
	
	@After
	public void tearDown() {
		driver.quit();		
	}

}
