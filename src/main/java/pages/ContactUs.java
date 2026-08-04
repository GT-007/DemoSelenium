package pages;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ContactUs {

	WebDriver driver;
	
	@FindBy(xpath = "//h2[@class='title text-center']")
	WebElement wel_contactTitile;
	
	@FindBy(xpath="//input[@data-qa='name']")
	WebElement txt_name;
	
	@FindBy(xpath="//input[@data-qa='email']")
	WebElement txt_email;

	@FindBy(xpath="//input[@data-qa='subject']")
	WebElement txt_subject;

	@FindBy(xpath="//textarea[@data-qa='message']")
	WebElement txt_message;

	@FindBy(xpath="//input[@name='upload_file']")
	WebElement wel_upload;

	@FindBy(xpath="//input[@data-qa='submit-button']")
	WebElement btn_submit;
	
	@FindBy(xpath="//div[@class='status alert alert-success']")
	WebElement wel_detailsubmitted;
	
	public ContactUs(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	public boolean fun_contactPgPresent()
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		try {
			wait.until(ExpectedConditions.visibilityOf(wel_contactTitile));
			
		}
		catch(Exception e)
		{
			return false;
		}
			
		return true;
	}
	
	public boolean fun_fillDetailsAndUploadFIle(Map<String, String> mapTestData)
	{
		String rootPath = System.getProperty("user.dir");
		String strFilePath = rootPath+"/src/main/resources/uploadFile.txt";
		
		txt_name.sendKeys(mapTestData.get("UserName"));
		txt_email.sendKeys(mapTestData.get("Email"));
		txt_subject.sendKeys(mapTestData.get("Subject"));
		txt_message.sendKeys(mapTestData.get("Message"));
		System.out.println(strFilePath);
		wel_upload.sendKeys(strFilePath);
		
		btn_submit.submit();
		
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.alertIsPresent());
        
		Alert alert = driver.switchTo().alert();
	
		
		if (alert.getText().equals("Press OK to proceed!"))
			alert.accept();
		else
			return false;
		//driver.switchTo().defaultContent();
		
		if(wel_detailsubmitted.isDisplayed())
		{
			String strMessage = wel_detailsubmitted.getText();
			if(strMessage.equals("Success! Your details have been submitted successfully."))
			{
				return true;
			}
			else
				return false;
		}
		
		else
			return false;

		
	}
	


}
