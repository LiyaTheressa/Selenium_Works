package jUnitpkg;

//import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Amazonpgm {
	
	ChromeDriver driver;
	
	@Before
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
	}
	
	
	@Test
	public void task() {
		WebElement search=driver.findElement(By.xpath("//input[contains(@id, 'twotabsearchtextbox')]"));
		search.sendKeys("mobiles");
		
		WebElement searchIcon=driver.findElement(By.xpath("//input[contains(@id, 'nav-search-submit-button')]"));
		searchIcon.click();
		
		WebElement navigationBar=driver.findElement(By.xpath("//a[contains(text(), 'New Releases')]"));
		navigationBar.click();
		
		//WebElement product=driver.findElement(By.xpath("//div[contains(@id, 'B0FV7LW8BW')]"));
		//product.click();
		
		WebElement cart=driver.findElement(By.xpath("//div[contains(@id, 'nav-cart-count-container')]"));
		cart.click();
		
		WebElement signIn=driver.findElement(By.xpath("//span[contains(@id, 'nav-link-accountList-nav-line-1')]"));
		signIn.click();
	}
	
//	@After
//	public void task() {
		
//	}

}
