package jUnitpkg;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.chrome.ChromeDriver;

public class Facebook {
	
	ChromeDriver driver;
	
	@Before
	public void setup()
	{
		driver= new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void verify()
	{
		String exp_title="Facebook – log in or sign up";
		String act_title=driver.getTitle();
		System.out.println(act_title);
		
		if(exp_title.equals(act_title))
		{
			System.out.println("Title Matched");
		}
		else
		{
			System.out.println("Title Not Matched");
		}
		
	}
	
	@After
	public void tear_down()
	{
		driver.quit();                                     // to close browser window
		//driver.close();
	}

}
