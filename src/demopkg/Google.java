package demopkg;

import org.openqa.selenium.chrome.ChromeDriver;

public class Google {

	public static void main(String[] args) {
		ChromeDriver driver= new ChromeDriver();
		//FirefoxDriver driver=new FirefoxDriver();
		//EdgeDriver driver=new EdgeDriver();
		
		driver.get("https://www.google.com/");                // to open url
		
		String exp_title = "Google";
		String act_title=driver.getTitle();                   // to retrieve title
		
		if(exp_title.equals(act_title))
		{
			System.out.println("Title Matched");
		}
		else
		{
			System.out.println("Title Not Matched");
		}
		
		driver.close();                                        //to close browser window
	    	
	}

}
