package jUnitpkg;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.chrome.ChromeDriver;

public class Text_Verify {
	
    ChromeDriver driver;

    @Before
    public void setUp() {
        driver = new ChromeDriver();       // Open Chrome browser
        driver.get("https://www.google.com/");
        driver.manage().window().minimize();
    }

    @Test
    public void verifyText() {
        String src = driver.getPageSource(); // Get the source code
         
        if(src.contains("google"))
        {
        	System.out.println("Text Matched");
        }
        else
        {
        	System.out.println("Text not Matched");
        }
    }

    @After
    public void tearDown() {
        driver.quit();
    }

}
