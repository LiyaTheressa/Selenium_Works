package testNGpkg;

import java.io.FileInputStream;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class DataDrivenPgm3 {
	ChromeDriver driver;
	
	@BeforeTest
	public void setUp() {
		driver = new ChromeDriver();
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void login() throws Exception {
		
		FileInputStream details = new FileInputStream("E:\\LIYA Study Testing\\Selenium Works\\Data Driven Testing\\login2.xlsx");
		XSSFWorkbook data = new XSSFWorkbook(details);
		XSSFSheet current = data.getSheet("Login1");
		int rowcount = current.getLastRowNum();
		
		for(int i=1; i<=rowcount; i++) {
			
			String username = current.getRow(i).getCell(0).getStringCellValue();
			String password = current.getRow(i).getCell(1).getStringCellValue();
			
			System.out.println("Username: "+username);
			System.out.println("Password: "+password);
			
			driver.navigate().refresh();
			
			driver.findElement(By.xpath("//*[@id=\"user-name\"]")).sendKeys(username);
			driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys(password);
			
			Thread.sleep(3000);
			
			driver.findElement(By.xpath("//*[@id=\"login-button\"]")).click();
			
			String exp = "https://www.saucedemo.com/inventory.html";
			String act = driver.getCurrentUrl();
			
			if (act.equals(exp)) {
				System.out.println("Login Success");
			}
			else {
				System.out.println("Login Failed");
			}
		}	
	}
	
	@AfterTest
	public void tearDown() {
		driver.quit();
	}

}
