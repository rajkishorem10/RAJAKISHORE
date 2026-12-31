package com.lifesheild.testcase;

import java.io.IOException;
import org.testng.annotations.Test;
import com.lifesheild.base.Basetest;
import com.lifesheild.pages.CASE_PAGE_12;
import com.lifesheild.pages.LOG_IN;

public class TC_012_AddCustomers extends Basetest
{
	@Test()
	public void logIn()  
	{
		LOG_IN log_IN=new LOG_IN(driver);
		log_IN.clickOnInsuranceAdvisory();
		log_IN.signIn();

	}

	@Test(dependsOnMethods = "logIn")
	public void addCustomer() throws IOException
	{
		CASE_PAGE_12 customer=new CASE_PAGE_12(driver);
		customer.add();
	}
}