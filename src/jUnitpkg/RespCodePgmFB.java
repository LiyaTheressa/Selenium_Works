package jUnitpkg;

import java.net.HttpURLConnection;
import java.net.URI;
import java.util.List;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RespCodePgmFB {	
	ChromeDriver driver;
	
	@Before
	public void setUp() {
		driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().minimize();		
	}
	
	@Test
	public void links() {
		List<WebElement> li = driver.findElements(By.tagName("a"));
		System.out.println("Total No. of Links: "+li.size());
		
		for(WebElement all:li) {
			String link = all.getDomAttribute("href");
			verify(link);
		}
	}

	private void verify(String link) {		
		try {		
		URI ob=new URI(link);
		HttpURLConnection con=(HttpURLConnection)ob.toURL().openConnection();
		
		if(con.getResponseCode()==200) {
			System.out.println("Valid Link - Response code = 200 : "+link);
		}
		else if (con.getResponseCode()==404) {
			System.out.println("Broken Link - Response Code = 400: "+link);
		}
		else {
			System.out.println("Invalid Link: "+link);
		}
	}
		catch (Exception e)  {
			System.out.println(e.getMessage());			
		}
	}
	@After
	public void tearDown () {
		driver.quit();
	}
}
