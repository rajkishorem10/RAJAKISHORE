package com.lifesheild.testcase;

import java.io.IOException;

import org.testng.annotations.Test;

import com.lifesheild.base.Basetest;
import com.lifesheild.pages.CASE_PAGE_16;
import com.lifesheild.pages.LOG_IN;



public class TC_016_Block_Duplicate extends Basetest
{
	@Test(groups = "smoke")
	public void logIn()
	  {
		LOG_IN loginPage=new LOG_IN(driver);
		loginPage.clickOnInsuranceAdvisory();
		loginPage.signIn();
	  }
	     
	@Test(dependsOnMethods = "logIn",groups = "functioal")
	public void addcustomer() throws IOException
	{
		CASE_PAGE_16 customer=new CASE_PAGE_16(driver);
		customer.addcustomer();
		customer.anotherCustomer1();
		customer.anotherCustomer2();
		
	}
	
	@Test(dependsOnMethods = "addcustomer",groups = "regreesion")
	public void validateAndShow()
	{
		CASE_PAGE_16 customer=new CASE_PAGE_16(driver);
		customer.errorMsgShow();
		customer.validateErrorMsg();
	  }	
}
