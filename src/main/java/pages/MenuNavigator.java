package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class MenuNavigator {
	
	WebDriver driver;
	
	@FindBy(xpath="//a[@href='/products']")
	private WebElement lnk_products;
	
	@FindBy(xpath="//a[@href='/contact_us']")
	private WebElement lnk_contactUs;
	
	public MenuNavigator(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver, this );
	}
	
	public void fun_navigator(String pageName)
	{
		pageName = pageName.toUpperCase();
		switch(pageName)
		{
			case "PRODUCTS" :
				lnk_products.click();
				break;
			
			case "CONTACT_US":
				lnk_contactUs.click();
				break;
				
			default :
				System.err.println("Wrong Navigator paraneter : "+pageName);
		}
	}

}
