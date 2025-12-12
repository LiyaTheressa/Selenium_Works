package jUnitpkg;

import java.util.List;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LinkCount {
ChromeDriver driver;
	
	@Before
	public void setup() {
		driver= new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void verify() {
		
		WebElement forgot=driver.findElement(By.xpath("//a[contains(text(), 'Forgotten password?')]"));
		
		String link=forgot.getDomAttribute("href");
		System.out.println(link);
		
		List<WebElement> li=driver.findElements(By.tagName("a"));
		int linkcount = li.size();
		System.out.println("No of links = "+linkcount);
		
		if (linkcount==30) {
			System.out.println("True");
		}
		else {
			System.out.println("False");
		}
		
		for (WebElement e : li ) {
			String links = e.getDomAttribute("href");
			String linktexts=e.getText();
			System.out.println(links + "---" + linktexts);
		}			
	}
	
	@After
	public void tearDown () {
		driver.quit();
	}

}
