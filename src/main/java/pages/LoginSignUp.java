package pages;

import java.time.Duration;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginSignUp {

	WebDriver driver;
	
	//******* Login objects **********
	@FindBy(xpath = "//input[@data-qa='login-email']")
	private WebElement txt_emailAddLogin;
	
	@FindBy(xpath = "//input[@data-qa='login-password']")
	private WebElement txt_password;
	
	@FindBy(xpath = "//button[@data-qa='login-button']")
	private WebElement btn_loginIn;
	
	@FindBy(xpath = "//p[text()='Your email or password is incorrect!']")
	private WebElement wel_LoginErr;
	
	//******** Sign up objects **********
	@FindBy(xpath = "//input[@data-qa='signup-email']")
	private WebElement txt_emailAddSignUp;
	
	@FindBy(xpath = "//input[@data-qa='signup-name']")
	private WebElement txt_name;
	
	@FindBy(xpath = "//button[@data-qa='signup-button']")
	private WebElement btn_signUp;
	
	
	
	//****** class constructor *********
	public LoginSignUp(WebDriver driver1)
	{
		driver = driver1;
		PageFactory.initElements(driver, this);	
	}
	
	public void fun_login(String strEmail, String strPassword)
	{
		System.out.println("fun_login : Start");
		
		txt_emailAddLogin.sendKeys(strEmail);
		txt_password.sendKeys(strPassword);
		btn_loginIn.click();
		
		System.out.println("fun_login : End");
        	
	}
	
	public boolean fun_loginWithWrongPassword(String strEmail)
	{
		
		txt_emailAddLogin.sendKeys(strEmail);
		txt_password.sendKeys("ABCDEFG");
		btn_loginIn.click();		
		
		WebDriverWait wait = new WebDriverWait(driver , Duration.ofSeconds(10));
		
		try
		{
			wait.until(ExpectedConditions.visibilityOf(wel_LoginErr));
			return true;
		}
		catch(TimeoutException e)
		{
			return false;
		}
		
	}
	public void fun_SignUp(String strEmail, String strName)
	{
		System.out.println("fun_SignUp : Start");
		
			txt_emailAddSignUp.sendKeys(strEmail);
			txt_name.sendKeys(strName);
			btn_signUp.click();
			
		System.out.println("fun_SignUp : End");
	}
	
	public Boolean fun_loginSignUpPgPresent()
	{
		
		if (btn_loginIn.isDisplayed())
			return true;
		else
			return false;
		
		
	}
}
