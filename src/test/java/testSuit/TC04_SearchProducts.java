//login >> validate login >> navigate to product>> Validate product page>>search ur polo Tshirt >> validate the Tshirt >> Logout>
package testSuit;

import org.testng.annotations.Test;
import base.BaseClass;
import pages.Home;
import pages.LoginSignUp;
import pages.MenuNavigator;
import pages.Product;
import utils.GenericFunctionLib;
import utils.ReportLogger;


public class TC04_SearchProducts extends BaseClass{
  @Test
  public void test() {
	  
	  boolean bol_status;
	  String strTestStepDescription;
	  LoginSignUp login = new LoginSignUp(objDriver);
	  Home home = new Home(objDriver);
	  MenuNavigator navigator = new MenuNavigator(objDriver);
	  Product product = new Product(objDriver);
	  
	  GenericFunctionLib genericFun = new GenericFunctionLib(objDriver, objExtentIndividualTest);
	  
	  //************************************************************************************************8
	  //Step : 1
	  strTestStepDescription ="Login to Application and validate"; 
	  ReportLogger.fun_logInfoStepInReport(objDriver, objExtentIndividualTest, 1, strTestStepDescription);
	  
	  login.fun_login(objProp.getProperty("strEmailId"), objProp.getProperty("strPassword"));
	  bol_status = home.fun_LoggedInHomePgPresent();
	  genericFun.fun_compareBolVariable(bol_status, true);
	  
	  //*************************************************************************************************
	  //Step : 2
	  strTestStepDescription ="Navigate to product page and validate"; 
	  ReportLogger.fun_logInfoStepInReport(objDriver, objExtentIndividualTest, 2, strTestStepDescription);
	  
	  navigator.fun_navigator("PRODUCTS");
	  bol_status = product.fun_productPgPresent();
	  genericFun.fun_compareBolVariable(bol_status, true);
	  
	  //**************************************************************************************************
	  //Step : 3
	  strTestStepDescription ="Search Iteam and validate";
	  ReportLogger.fun_logInfoStepInReport(objDriver, objExtentIndividualTest, 3, strTestStepDescription);
	  
	  product.SearchItems(MapTestData.get("Product"));
	  bol_status= product.verifyProductResult();
	  genericFun.fun_compareBolVariable(bol_status, true);
	  
	  //**************************************************************************************************
	
  }
}


