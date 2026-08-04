package pages;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Product {
	
	WebDriver driver;
	
	//********Object on Products Page**********
	@FindBy(xpath = "//input[@id='search_product']")
	private WebElement txt_searchbox;
	
	//By by_txtsearchbox = By.xpath("//input[@id='search_product']");
	
	@FindBy(xpath = "//button[@id='submit_search']")
	private WebElement btn_search;
	
	@FindBy(xpath = "//p[text()='Premium Polo ']")
	private WebElement wel_Product;
	
	
	//****** class constructor *********
		public Product(WebDriver driver1)
		{
			driver = driver1;
			PageFactory.initElements(driver, this);	
		}
	
		
		public boolean fun_productPgPresent()
		{
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			try 
			{
				wait.until(ExpectedConditions.visibilityOf(txt_searchbox));
			}
			catch(Exception e)
			{
				return false;
			}
			
			return true;
		}
		public void SearchItems(String Items)
		{
			System.out.println("SearchItems : Start");
			
			txt_searchbox.sendKeys(Items);
			btn_search.click();
			
			
			System.out.println("SearchItems : End");
	        	
		}
		 public boolean verifyProductResult() {

				WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
				try {
					wait.until(ExpectedConditions.visibilityOf(wel_Product));
				}
				catch(Exception e)
				{
					return false;
				}
					
				return true;
		    }
		
	}

