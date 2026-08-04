package testSuit;

import org.testng.annotations.Test;

import base.BaseClass;
import pages.ContactUs;
import pages.Home;
import pages.LoginSignUp;
import pages.MenuNavigator;
import utils.GenericFunctionLib;
import utils.ReportLogger;

public class TC05_ContactUsFrom extends BaseClass{
  @Test
  public void test() {
	  
	  boolean bol_status;
	  String strTestStepDescription;
	  LoginSignUp login = new LoginSignUp(objDriver);
	  Home home = new Home(objDriver);
	  MenuNavigator navigator = new MenuNavigator(objDriver);
	  ContactUs contact = new ContactUs(objDriver);
	  
	  GenericFunctionLib genericFun = new GenericFunctionLib(objDriver, objExtentIndividualTest);
	  
	  //*****************************************************************************************************
	  //Step : 1
	  strTestStepDescription = "Login to the application";
	  ReportLogger.fun_logInfoStepInReport(objDriver, objExtentIndividualTest, 1, strTestStepDescription);
	  
	  login.fun_login(objProp.getProperty("strEmailId"), objProp.getProperty("strPassword"));
	  
	  //****************************************************************************************************8
	  //Step : 2
	  strTestStepDescription = "Validate that Home page is displayed with logout button.";
	  ReportLogger.fun_logInfoStepInReport(objDriver, objExtentIndividualTest, 2, strTestStepDescription);
	  
	  bol_status = home.fun_LoggedInHomePgPresent();
	  genericFun.fun_compareBolVariable(bol_status, true);
	  
	  //*****************************************************************************************************
	  //Step : 3
	  strTestStepDescription = "Navigate to contact us page and validate that contact page is displayed";
	  ReportLogger.fun_logInfoStepInReport(objDriver, objExtentIndividualTest, 3, strTestStepDescription);
	  
	  navigator.fun_navigator("CONTACT_US");
	  bol_status = contact.fun_contactPgPresent();
	  genericFun.fun_compareBolVariable(bol_status, true);
	  
	  //******************************************************************************************************
	  //Step : 4
	  strTestStepDescription = "Fill details, upload file, click submit button and validate";
	  ReportLogger.fun_logInfoStepInReport(objDriver, objExtentIndividualTest, 3, strTestStepDescription);
	  
	  bol_status = contact.fun_fillDetailsAndUploadFIle(MapTestData);
	  genericFun.fun_compareBolVariable(bol_status, true);	
	  
	  //******************************************************************************************************
	  
  }
}
