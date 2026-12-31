package com.lifesheild.pages;

import java.io.IOException;

import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

import com.lifesheild.basepage.Basepage;
import com.lifesheild.utilities.ExcelLibray;




public class CASE_PAGE_13 extends Basepage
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
	private WebElement addbutton ;

	
	@FindBy(xpath = "//button[text()='Edit']")
	private WebElement edit;
	
	@FindBy(id="c-cancel-btn")
	private WebElement cancelEdit;

	@FindBy(id="c-submit-btn")
	private WebElement updateCustomer;

	@FindBy(id="c-search")
	private WebElement serchBox;

	@FindBy(xpath = "//div[@class='tabular-nums font-semibold']")
	private WebElement updateIncome;

	public CASE_PAGE_13(WebDriver driver) 
	{
		super(driver);	
	}
  
	public void add() throws IOException
	{
		wait.until(ExpectedConditions.visibilityOf(firstname));
		firstname.clear();
		firstname.sendKeys(ExcelLibray.getStringDataFromCell("Customer Detail", 3, 0));

		wait.until(ExpectedConditions.visibilityOf(lastname));
		lastname.clear();
		lastname.sendKeys(ExcelLibray.getStringDataFromCell("Customer Detail", 3, 1));

		wait.until(ExpectedConditions.visibilityOf(dob));
		dob.clear();
		dob.sendKeys(ExcelLibray.getStringDataFromCell("Customer Detail", 3, 2));

		wait.until(ExpectedConditions.visibilityOf(gender));
		selectVisibleTextFromDropdown(gender, "Male");

		wait.until(ExpectedConditions.visibilityOf(mob));
		mob.clear();
		mob.sendKeys(ExcelLibray.getStringDataFromCell("Customer Detail", 3, 3));

		wait.until(ExpectedConditions.visibilityOf(email));
		email.clear();
		email.sendKeys(ExcelLibray.getStringDataFromCell("Customer Detail", 3, 4));

		wait.until(ExpectedConditions.visibilityOf(pan));
		pan.clear();
		pan.sendKeys(ExcelLibray.getStringDataFromCell("Customer Detail", 3, 5));

		wait.until(ExpectedConditions.visibilityOf(occupation));
		selectVisibleTextFromDropdown(occupation, "Standard (Salaried / Professional)");

		wait.until(ExpectedConditions.visibilityOf(income));
		income.clear();
		income.sendKeys(ExcelLibray.getStringDataFromCell("Customer Detail", 3,6 ));

		wait.until(ExpectedConditions.visibilityOf(adress));
		adress.clear();
		adress.sendKeys(ExcelLibray.getStringDataFromCell("Customer Detail", 3, 7));


		try 
		{
			wait.until(ExpectedConditions.visibilityOf(addbutton));
			addbutton.click();
		} 
		catch (ElementClickInterceptedException e) 
		{
			js.executeScript("arguments[0].click()",addbutton );
		}

	} 
	
	public void edit() throws IOException 
	{
		try
		{
			wait.until(ExpectedConditions.visibilityOf(edit));
			edit.click();
		}
		catch(ElementClickInterceptedException e)
		{
			js.executeScript("arguments[0].click()", edit);
		}

		wait.until(ExpectedConditions.visibilityOf(income));
		income.clear();
		income.sendKeys(ExcelLibray.getStringDataFromCell("Customer Detail", 3, 8));
	}
	
	public void canelEdit()
	{
		try
		{
			wait.until(ExpectedConditions.visibilityOf(cancelEdit));
			cancelEdit.click();
		}
		catch(ElementClickInterceptedException e)
		{
			js.executeScript("arguments[0].click()", cancelEdit);
		}
	}
	
	public void validateUpdateIncome()
	{
		wait.until(ExpectedConditions.visibilityOf(updateIncome));
		if(updateIncome.getText().equals("₹10,00,000"))
		{
			System.out.println("income is not updated");
		}  
		else
		{
			System.out.println("income is  updated");  
		}
	}
	
	public void editAgain() throws IOException
	{
	     edit.click();
         income.sendKeys(ExcelLibray.getStringDataFromCell("Customer Detail", 3, 8));
		 try
		    {
			  wait.until(ExpectedConditions.visibilityOf(updateCustomer));
			  updateCustomer.click();
		    }
		 catch(ElementClickInterceptedException e)
			{
			   js.executeScript("arguments[0].click()", updateCustomer); 
			}
	}
	
	public void serchBox()
	{
	   wait.until(ExpectedConditions.visibilityOf(serchBox)); 
	   serchBox.sendKeys("rajkishore maharana");
	}	
}
