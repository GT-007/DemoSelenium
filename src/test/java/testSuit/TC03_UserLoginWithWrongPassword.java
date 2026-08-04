package testSuit;


import org.testng.annotations.Test;
import base.BaseClass;
import utils.GenericFunctionLib;
import utils.ReportLogger;
import pages.*;

public class TC03_UserLoginWithWrongPassword extends BaseClass{
  @Test
  public void test() {
	  LoginSignUp login = new LoginSignUp(objDriver);
	  GenericFunctionLib genericFun = new GenericFunctionLib(objDriver, objExtentIndividualTest);
	  boolean bol_status;
	  String strTestStepDescription;

	  //*******************************************************************************************
	  //Step : 1
	  strTestStepDescription = "Login to the application with valid id but wrong password";	  
	  ReportLogger.fun_logInfoStepInReport(objDriver, objExtentIndividualTest, 1, strTestStepDescription);
	  
	  bol_status = login.fun_loginWithWrongPassword(objProp.getProperty("strEmailId"));
	  genericFun.fun_compareBolVariable(bol_status, true);
	  
	  //********************************************************************************************
  }
}
