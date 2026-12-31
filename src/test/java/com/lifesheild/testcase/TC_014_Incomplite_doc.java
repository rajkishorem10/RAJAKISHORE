package com.lifesheild.testcase;

import java.io.IOException;

import org.testng.annotations.Test;

import com.lifesheild.base.Basetest;
import com.lifesheild.pages.CASE_PAGE_14;
import com.lifesheild.pages.LOG_IN;




public class TC_014_Incomplite_doc extends Basetest
{
  @Test(groups = "smoke")
  public void logIn()
  {
	LOG_IN loginPage=new LOG_IN(driver);
	loginPage.clickOnInsuranceAdvisory();
	loginPage.signIn();
  }
  
  @Test(dependsOnMethods = "logIn",groups = "functional") 
  public void addcustomer() throws IOException
  {
	CASE_PAGE_14 customer=new CASE_PAGE_14(driver);
	customer.addcustomer();
  }
  
  @Test(dependsOnMethods = "addcustomer",groups = "regression")
  public void validateAndShow()
  {
	CASE_PAGE_14 customer=new CASE_PAGE_14(driver);  
	customer.errorMsgShow();
	customer.validateErrorMsg();
  }
}


