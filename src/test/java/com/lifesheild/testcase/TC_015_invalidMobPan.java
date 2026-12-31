package com.lifesheild.testcase;

import java.io.IOException;

import org.testng.annotations.Test;

import com.lifesheild.base.Basetest;
import com.lifesheild.pages.CASE_PAGE_15;
import com.lifesheild.pages.LOG_IN;





public class TC_015_invalidMobPan extends Basetest
{
	@Test(groups = "smoke" )
	public void logIn()
	  { 
		
		LOG_IN loginPage=new LOG_IN(driver);
		loginPage.clickOnInsuranceAdvisory();
		loginPage.signIn();
	  }
	@Test(dependsOnMethods = "logIn",groups = "functional")
	public void addCustomer() throws IOException
	{
		CASE_PAGE_15 customer=new CASE_PAGE_15(driver);
		customer.addcustomer();
	}

		@Test(dependsOnMethods = "addCustomer",groups = "functional")
		public void errorAndValidateMob()
		{
		CASE_PAGE_15 customer=new CASE_PAGE_15(driver);
		customer.errorMobNo();
		customer.validateErrorMobNo();
		}
		
		@Test(dependsOnMethods = "addCustomer",groups = "regression")
		public void errorAndValidatePan() throws IOException
		{
		CASE_PAGE_15 customer=new CASE_PAGE_15(driver);
        customer.invaliPan();
        customer.invlaidPanNo();
        customer.validatePanNo();
        
	  }	
}
