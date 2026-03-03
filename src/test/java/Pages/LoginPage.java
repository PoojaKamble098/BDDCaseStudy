package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	
	@FindBy(name="email")
	WebElement uname;

	@FindBy(name="password")
	WebElement pwd;
	
	@FindBy(xpath=("//button[text()='Login']"))
	WebElement loginBtn;
	
	public LoginPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	//Action
	public void loginIntoApp(String strUser, String strPwd) {
		uname.sendKeys(strUser);
		pwd.sendKeys(strPwd);
		loginBtn.click();
	}
}
