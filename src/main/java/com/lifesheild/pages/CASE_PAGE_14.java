package com.lifesheild.pages;

import java.io.IOException;

import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
//import org.testng.Assert;
import org.testng.Reporter;

import com.lifesheild.basepage.Basepage;
import com.lifesheild.utilities.ExcelLibray;




public class CASE_PAGE_14 extends Basepage
{
	@FindBy(id="c-ln")
	private WebElement lastname ;
	
	@FindBy(id="c-gen")
	private WebElement gender ;
	
	@FindBy(id="c-mob")
	private WebElement mob ;
	
	@FindBy(id="c-mail")
	private WebElement email ;
	
	@FindBy(id="c-occ")
	private WebElement occupation ;
	
	@FindBy(id="c-note")
	private WebElement alticont ;
	
	@FindBy(id="c-submit-btn")
	private WebElement saveCustomer ;
	
	@FindBy(id="c-err")
	private WebElement mandatory;
	
	public  CASE_PAGE_14(WebDriver driver)
	{
		super(driver);
	}
	
	public void addcustomer() throws IOException
	{
		wait.until(ExpectedConditions.visibilityOf(lastname));
		lastname.sendKeys(ExcelLibray.getStringDataFromCell("Customer Detail", 3, 1));
		
		wait.until(ExpectedConditions.visibilityOf(gender));
		selectVisibleTextFromDropdown(gender, "Male");
		
		wait.until(ExpectedConditions.visibilityOf(mob));
		mob.sendKeys(ExcelLibray.getStringDataFromCell("Customer Detail", 3, 3));
		
		wait.until(ExpectedConditions.visibilityOf(occupation));
		selectVisibleTextFromDropdown(occupation, "Standard (Salaried / Professional)");
		
		try
		{
			wait.until(ExpectedConditions.visibilityOf(saveCustomer));
			saveCustomer.click(); 
		}
		catch(ElementClickInterceptedException e)
		{
			js.executeScript("arguments[0].click()",saveCustomer ); 
		}		
	}
	
	public void errorMsgShow()
	{
		if(mandatory.isDisplayed())
		{
			Reporter.log("message properly display",true);
		}
		else
		{
			Reporter.log("message is not displayed",true);
		}
	}
	public void validateErrorMsg()
	{
		if(mandatory.getText().equals("Please fill all mandatory (*) fields."))
		{
			Reporter.log("additio of customer unsuccessful",true);
		}
		else
		{
			Reporter.log("additio of customer successful",true);
		}
		
		
		Assert.assertEquals(mandatory.getText(), "Please fill all mandatory (*) fields.","additio of customer successful");
		Reporter.log("additio of customer unsuccessful",true);
	}
}
