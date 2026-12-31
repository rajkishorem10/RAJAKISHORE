package com.lifesheild.pages;

import java.io.IOException;

import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Reporter;

import com.lifesheild.basepage.Basepage;
import com.lifesheild.utilities.ExcelLibray;




public class CASE_PAGE_15 extends Basepage
{
	
	@FindBy(id="c-fn")
	private WebElement firstname;
	
	@FindBy(id="c-ln")
	private WebElement lastname ;
	
	@FindBy(id="c-dob")
	private WebElement dob ;
	
	@FindBy(id="c-gen")
	private WebElement gender ;
	
	@FindBy(id="c-mob")
	private WebElement mob ;
	
	@FindBy(id="c-mail")
	private WebElement email ;
	
	@FindBy(id="c-pan")
	private WebElement pan ;
	
	@FindBy(id="c-occ")
	private WebElement occupation ;
	
	@FindBy(id="c-inc")
	private WebElement income ;
	
	@FindBy(id="c-addr")
	private WebElement adress ;
	
	@FindBy(id="c-note")
	private WebElement alticont ;
	
	@FindBy(id="c-submit-btn")
	private WebElement savecustomer ;
	
	@FindBy(id="c-err")
	private WebElement errormob;
	
	public CASE_PAGE_15(WebDriver driver) 
	{
		super(driver);
		
	}
	public void addcustomer() throws IOException
	{
		wait.until(ExpectedConditions.visibilityOf(firstname));
		firstname.sendKeys(ExcelLibray.getStringDataFromCell("Customer Detail", 3, 0));
 
		wait.until(ExpectedConditions.visibilityOf(lastname)); 
		lastname.sendKeys(ExcelLibray.getStringDataFromCell("Customer Detail", 3, 1));

		wait.until(ExpectedConditions.visibilityOf(dob));
		dob.sendKeys(ExcelLibray.getStringDataFromCell("Customer Detail", 3, 2));

		wait.until(ExpectedConditions.visibilityOf(gender));
		selectVisibleTextFromDropdown(gender, "Male");
		 
		 wait.until(ExpectedConditions.visibilityOf(mob));
		 mob.sendKeys("5123456789");
		 
		 wait.until(ExpectedConditions.visibilityOf(email));
		 email.sendKeys(ExcelLibray.getStringDataFromCell("Customer Detail", 3, 4));

		 wait.until(ExpectedConditions.visibilityOf(pan));
		 pan.sendKeys(ExcelLibray.getStringDataFromCell("Customer Detail", 3, 5));
		 
		 wait.until(ExpectedConditions.visibilityOf(occupation));
		 selectVisibleTextFromDropdown(occupation, "Standard (Salaried / Professional)");
		 
		 wait.until(ExpectedConditions.visibilityOf(income));
		 income.sendKeys(ExcelLibray.getStringDataFromCell("Customer Detail", 3, 6));

		 wait.until(ExpectedConditions.visibilityOf(adress));
		 adress.sendKeys(ExcelLibray.getStringDataFromCell("Customer Detail", 3, 7));
	
		 try 
		  {
			wait.until(ExpectedConditions.visibilityOf(savecustomer));
			savecustomer.click();
		  } 
		catch (ElementClickInterceptedException e) 
		{
			js.executeScript("arguments[0].click()",savecustomer );
		}
			
   } 
	
	public void errorMobNo()
	{
		if(errormob.isDisplayed())
		{
			Reporter.log("message properly display",true);
		}
		else
		{
			Reporter.log("message is not displayed",true);
		}
	}
	
	public void validateErrorMobNo()
	{
		if(errormob.getText().equals("Mobile must be 10 digits starting with 6–9."))
		{
			Reporter.log("additio of customer unsuccessful",true);
		}
		else
		{
			Reporter.log("additio of customer successful",true);
		}
	}
	
	public void invaliPan() throws IOException
	{
		wait.until(ExpectedConditions.visibilityOf(mob));
		mob.clear();
		mob.sendKeys(ExcelLibray.getStringDataFromCell("Customer Detail", 3, 3));
		
		wait.until(ExpectedConditions.visibilityOf(pan));
		pan.clear();
		pan.sendKeys("ABC123456F");
		
		try 
		  {
			wait.until(ExpectedConditions.visibilityOf(savecustomer));
			savecustomer.click();
		  } 
		catch (ElementClickInterceptedException e) 
		{
			js.executeScript("arguments[0].click()",savecustomer );
		}
		
	}
	
	public void invlaidPanNo()
	{
		if(errormob.isDisplayed())
		{
			Reporter.log("message properly display",true);
		}
		else
		{
			Reporter.log("message is not displayed",true);
		}
	}
	
	public void validatePanNo()
	{
		if(errormob.getText().equals("PAN must be 10 characters (e.g., ABCDE1234F)."))
		{
			Reporter.log("additio of customer unsuccessful1",true);
		}
		else
		{
			Reporter.log("additio of customer successful1",true);
		}
	}
}
