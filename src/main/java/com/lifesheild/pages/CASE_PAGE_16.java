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




public class CASE_PAGE_16 extends Basepage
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
	private WebElement errorMsg;
	
	public CASE_PAGE_16(WebDriver driver) 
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
		mob.sendKeys(ExcelLibray.getStringDataFromCell("Customer Detail", 3, 3)); 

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
	
	public void anotherCustomer1() throws IOException
	{
		wait.until(ExpectedConditions.visibilityOf(firstname));
		firstname.clear();
		firstname.sendKeys(ExcelLibray.getStringDataFromCell("Customer Detail", 2, 0));
 
		wait.until(ExpectedConditions.visibilityOf(lastname));
		lastname.clear();
		lastname.sendKeys(ExcelLibray.getStringDataFromCell("Customer Detail", 2, 1));

		wait.until(ExpectedConditions.visibilityOf(dob));
		dob.clear();
		dob.sendKeys(ExcelLibray.getStringDataFromCell("Customer Detail", 2, 2));

		wait.until(ExpectedConditions.visibilityOf(gender));
		selectVisibleTextFromDropdown(gender, "Male");

		wait.until(ExpectedConditions.visibilityOf(mob));
		mob.clear();
		mob.sendKeys(ExcelLibray.getStringDataFromCell("Customer Detail", 2, 3)); 

		wait.until(ExpectedConditions.visibilityOf(email));
		email.clear();
		email.sendKeys(ExcelLibray.getStringDataFromCell("Customer Detail", 2, 4));

		wait.until(ExpectedConditions.visibilityOf(pan));
		pan.clear();
		pan.sendKeys(ExcelLibray.getStringDataFromCell("Customer Detail", 2, 5));

		wait.until(ExpectedConditions.visibilityOf(occupation));
		selectVisibleTextFromDropdown(occupation, "Standard (Salaried / Professional)");

		wait.until(ExpectedConditions.visibilityOf(income));
		income.clear();
		income.sendKeys(ExcelLibray.getStringDataFromCell("Customer Detail", 2, 6));

		wait.until(ExpectedConditions.visibilityOf(adress));
		adress.clear();
		adress.sendKeys(ExcelLibray.getStringDataFromCell("Customer Detail", 2, 7));

	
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
	public void anotherCustomer2() throws IOException
	{
		wait.until(ExpectedConditions.visibilityOf(firstname));
		firstname.clear();
		firstname.sendKeys(ExcelLibray.getStringDataFromCell("Customer Detail", 4, 0));
 
		wait.until(ExpectedConditions.visibilityOf(lastname));
		lastname.clear();
		lastname.sendKeys(ExcelLibray.getStringDataFromCell("Customer Detail", 4, 1));

		wait.until(ExpectedConditions.visibilityOf(dob));
		dob.clear();
		dob.sendKeys(ExcelLibray.getStringDataFromCell("Customer Detail", 4, 2));

		wait.until(ExpectedConditions.visibilityOf(gender));
		selectVisibleTextFromDropdown(gender, "Male");

		wait.until(ExpectedConditions.visibilityOf(mob));
		mob.clear();
		mob.sendKeys(ExcelLibray.getStringDataFromCell("Customer Detail", 4, 3));
		

		wait.until(ExpectedConditions.visibilityOf(email));
		email.clear();
		email.sendKeys(ExcelLibray.getStringDataFromCell("Customer Detail", 4, 4));

		wait.until(ExpectedConditions.visibilityOf(pan));
		pan.clear();
		pan.sendKeys(ExcelLibray.getStringDataFromCell("Customer Detail", 4, 5));

		wait.until(ExpectedConditions.visibilityOf(occupation));
		selectVisibleTextFromDropdown(occupation, "Standard (Salaried / Professional)");

		wait.until(ExpectedConditions.visibilityOf(income));
		income.clear();
		income.sendKeys(ExcelLibray.getStringDataFromCell("Customer Detail", 4, 6));

		wait.until(ExpectedConditions.visibilityOf(adress));
		adress.clear();
		adress.sendKeys(ExcelLibray.getStringDataFromCell("Customer Detail", 4, 7));

	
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
	
	
	
	
	public void errorMsgShow()
	{
		if(errorMsg.isDisplayed())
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
		if(errorMsg.getText().equals("Duplicate blocked: PAN or Mobile already exists."))
		{
			Reporter.log("additio of customer unsuccessful",true);
		}
		else
		{
			Reporter.log("additio of customer successful",true);
		}
	}	
}
