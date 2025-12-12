package pomClass;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class FbLoginPageFact {
	
	WebDriver driver;
	
	@FindBy(xpath = "//*[@id=\"email\"]") WebElement fbemail;
	@FindBy(xpath = "//*[@id=\"pass\"]") WebElement fbpassword;
	@FindBy(xpath = "//button[contains(@name, 'login')]") WebElement fblogin;
	
	public FbLoginPageFact(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	public void loginMthd (String username, String password) {
		fbemail.sendKeys(username);
		fbpassword.sendKeys(password);
		fblogin.click();
	}
	

}
