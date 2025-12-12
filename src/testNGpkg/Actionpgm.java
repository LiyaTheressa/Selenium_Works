package testNGpkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Actionpgm {
	
	ChromeDriver driver;
	
	@BeforeTest
	public void setUp() {
		driver = new ChromeDriver();
		driver.get("https://demo.guru99.com/test/simple_context_menu.html");
		driver.manage().window().maximize();		
	}
	
	@Test
	public void click() throws Exception {
		WebElement right_click = driver.findElement(By.xpath("//*[@id=\"authentication\"]/span"));
		
		Actions act = new Actions(driver);
		act.contextClick(right_click);
		act.perform();
		
		WebElement edit = driver.findElement(By.xpath("//*[@id=\"authentication\"]/ul/li[1]"));
		edit.click();
		Thread.sleep(3000);
		driver.switchTo().alert().accept();
		
    	WebElement dblclk = driver.findElement(By.xpath("//*[@id=\"authentication\"]/button"));
    	act.doubleClick(dblclk).perform();
    	Thread.sleep(3000);
    	driver.switchTo().alert().accept();
    			
	}
	
	@AfterTest
	public void tearDown() {
		driver.quit();
	}

}
