package jUnitpkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathContains {
	ChromeDriver driver;
	
	@Before
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		driver.manage().window().maximize();
	}
	
	@Test
	public void login() {
		WebElement mail=driver.findElement(By.xpath("//input[contains(@id, 'login')]"));
		mail.sendKeys("abcde");
		
		WebElement signIn=driver.findElement(By.xpath("//a[contains(text(), 'Sign In')]"));
		
		String text=signIn.getText();
		System.out.println(text);
		
		String link=signIn.getDomAttribute("href");
		System.out.println(link);
		
		String titleatr=signIn.getDomAttribute("title");
		System.out.println(titleatr);
	}
	

}
