package testNGpkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class ActionsPgm1 {
	
	ChromeDriver driver;
	
	@BeforeTest
	public void setUp() {
		driver = new ChromeDriver();
		driver.get("https://webdriveruniversity.com/Actions/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void tasks() throws Exception {
		WebElement source = driver.findElement(By.xpath("//*[@id=\"draggable\"]/p/b"));
		WebElement target = driver.findElement(By.xpath("//*[@id=\"droppable\"]/p"));
		Actions act = new Actions(driver);
		act.dragAndDrop(source, target).perform();
		
		WebElement dblclick = driver.findElement(By.xpath("//*[@id=\"double-click\"]/h2"));
		act.doubleClick(dblclick).perform();
		
		WebElement hover1 = driver.findElement(By.xpath("//*[@id=\"div-hover\"]/div[1]/button"));
		act.moveToElement(hover1).perform();
		Thread.sleep(3000);
		WebElement link1 = driver.findElement(By.xpath("//*[@id=\"div-hover\"]/div[1]/div/a"));
		link1.click();
		Thread.sleep(3000);
		driver.switchTo().alert().accept();
		
		WebElement hover2 = driver.findElement(By.xpath("//*[@id=\"div-hover\"]/div[2]/button"));
		act.moveToElement(hover2).perform();
		Thread.sleep(3000);
		WebElement link2 = driver.findElement(By.xpath("//*[@id=\"div-hover\"]/div[2]/div/a"));
		link2.click();
		Thread.sleep(3000);
		driver.switchTo().alert().accept();
		
		WebElement hover3 = driver.findElement(By.xpath("//*[@id=\"div-hover\"]/div[3]/button"));
		act.moveToElement(hover3).perform();
		Thread.sleep(3000);
		WebElement link3 = driver.findElement(By.xpath("//*[@id=\"div-hover\"]/div[3]/div/a[1]"));
		link3.click();
		Thread.sleep(3000);
		driver.switchTo().alert().accept();
		WebElement link4 = driver.findElement(By.xpath("//*[@id=\"div-hover\"]/div[3]/div/a[2]"));
		link4.click();
		Thread.sleep(3000);
		driver.switchTo().alert().accept();
		
		WebElement hold = driver.findElement(By.xpath("//*[@id=\"click-box\"]"));
		act.clickAndHold(hold).perform();
		Thread.sleep(3000);		
	}
	
	@AfterTest
	public void tearDown() {
		driver.quit();
	}

}
