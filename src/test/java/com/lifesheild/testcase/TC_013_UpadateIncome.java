package com.lifesheild.testcase;

import java.io.IOException;
import org.testng.annotations.Test;

import com.lifesheild.base.Basetest;
import com.lifesheild.pages.CASE_PAGE_13;
import com.lifesheild.pages.LOG_IN;
import com.lifesheild.utilities.RetryAnalyzer;



public class TC_013_UpadateIncome extends Basetest
{
	@Test(groups = "smoke",retryAnalyzer = RetryAnalyzer.class)
	public void logIn()
	  {
		LOG_IN loginPage=new LOG_IN(driver);
		loginPage.clickOnInsuranceAdvisory();
		loginPage.signIn();
	  } 
	
	@Test(dependsOnMethods = "logIn",groups = {"smoke","functional"},retryAnalyzer = RetryAnalyzer.class)
		public void editCustomer() throws IOException
		{
		CASE_PAGE_13 customer=new CASE_PAGE_13(driver);
		customer.add();
		customer.edit();
		customer.canelEdit();
		customer.validateUpdateIncome();
		}
	
	@Test(dependsOnMethods = "logIn",groups = "regression",retryAnalyzer = RetryAnalyzer.class)
	public void editAndSerch() throws IOException
	{
		CASE_PAGE_13 customer=new CASE_PAGE_13(driver);
		customer.editAgain();
		customer.serchBox();	
	  }
}
