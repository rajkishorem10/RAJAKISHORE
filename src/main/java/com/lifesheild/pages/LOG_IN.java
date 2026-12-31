package com.lifesheild.pages;



import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

import com.lifesheild.basepage.Basepage;
import com.lifesheild.utilities.hasmap_credential;


//DECLARIZATION THE ELEMENT OF THE WEBPAGE:
public class LOG_IN extends Basepage
{
   @FindBy(xpath = "//button[text()='Insurance Advisor (IRDAI IC-38)']")
   private WebElement insuranceAdvisory;
   
   @FindBy(xpath = "//button[text()='KYC & AML Compliance Analyst']")
   private WebElement kycandaml;
   
   @FindBy(xpath = "//button[text()='Medical Underwriter']")
   private WebElement medical;
   
   @FindBy(xpath = "//button[text()='Policy Servicing & Billing']")
   private WebElement policy;
   
   @FindBy(xpath = "//button[text()='Claims Examiner (Maker)']")
   private WebElement claim;
   
   @FindBy(xpath = "//button[text()='Compliance Checker & Grievance']")
   private WebElement compliance;
   
   @FindBy(xpath = "//button[text()='System Administrator']")
   private WebElement system;
   
   @FindBy(xpath = "//button[text()='Customer (Policyholder)']")
   private WebElement customer;
   
   @FindBy(id="login-email")
   private WebElement username;
   
   @FindBy(id="login-pass")
   private WebElement password;
   
   @FindBy(id="remember-cred")
   private WebElement checkbox1;
   
   @FindBy(xpath = "//button[text()='Sign In']")
   private WebElement sighbutton;
   
   
   //INTIALIZATION THE ELEMENTS OF THE POM CLASS:
   public LOG_IN(WebDriver driver)
   {
	   super(driver);
   }
   
   
   //UTILIZATION THE ELEMENTS OF THE POM CLASS:
   public void clickOnInsuranceAdvisory()
   {
	   try {
		     wait.until(ExpectedConditions.visibilityOf(insuranceAdvisory));
		     insuranceAdvisory.click();
	       } 
	   catch (ElementClickInterceptedException e) 
	   {
		js.executeScript("arguments[0].click()",insuranceAdvisory );
	   }
   }
   
   public void clickOnKycAml()
   {
	   try {
		     wait.until(ExpectedConditions.visibilityOf(kycandaml));
		     kycandaml.click();
	       } 
	   catch (ElementClickInterceptedException e) 
	   {
		js.executeScript("arguments[0].click()",kycandaml );
	   }
   }
   
   public void clickOnComplianceAnalyst()
   {
	   try {
		     wait.until(ExpectedConditions.visibilityOf(kycandaml));
		     kycandaml.click();
	       } 
	   catch (ElementClickInterceptedException e) 
	   {
		js.executeScript("arguments[0].click()",kycandaml );
	   }
   }
   
   
   public void clickOnMedicalUnderwriter()
   {
	   try {
		     wait.until(ExpectedConditions.visibilityOf(medical));
		     medical.click();
	       } 
	   catch (ElementClickInterceptedException e) 
	   {
		js.executeScript("arguments[0].click()",medical );
	   }
   }
   
   public void clickOnPolicyServicingBilling()
   {
	   try {
		     wait.until(ExpectedConditions.visibilityOf(policy));
		     policy.click();
	       } 
	   catch (ElementClickInterceptedException e) 
	   {
		js.executeScript("arguments[0].click()",policy );
	   }
   }
   
   
   public void clickOnClaimsExaminer()  
   {
	   try {
		     wait.until(ExpectedConditions.visibilityOf(claim));
		     claim.click();
	       } 
	   catch (ElementClickInterceptedException e) 
	   {
		js.executeScript("arguments[0].click()",claim );
	   }
   }
   
   
   public void clickOnComplianceCheckerGrievance()
   {
	   try {
		     wait.until(ExpectedConditions.visibilityOf(compliance));
		     compliance.click();
	       } 
	   catch (ElementClickInterceptedException e) 
	   {
		js.executeScript("arguments[0].click()",compliance );
	   }
   }
   
   public void clickOnSystemAdministrator()
   {
	   try {
		     wait.until(ExpectedConditions.visibilityOf(system));
		     system.click();
	       } 
	   catch (ElementClickInterceptedException e) 
	   {
		js.executeScript("arguments[0].click()",system );
	   }
   }
   
   public void clickOnCustomer()
   {
	   try {
		     wait.until(ExpectedConditions.visibilityOf(customer));
		     customer.click();
	       } 
	   catch (ElementClickInterceptedException e) 
	   {
		js.executeScript("arguments[0].click()",customer );
	   }
   } 
  
   public void enterCredential()
   {
	   wait.until(ExpectedConditions.visibilityOf(username));
	   username.clear();
	   username.sendKeys(hasmap_credential.getUsername("Insurance Advisor (IRDAI IC-38)"));
	   
	   wait.until(ExpectedConditions.visibilityOf(password));
	   password.clear();
	   password.sendKeys(hasmap_credential.getPassword("Insurance Advisor (IRDAI IC-38)"));
       
       try
       {
    	   wait.until(ExpectedConditions.visibilityOf(checkbox1));
    	   checkbox1.click();
       }
       catch(ElementClickInterceptedException e)
       {
    	   js.executeScript("arguments.click()", checkbox1);
       }
	   
   }
   
   public void signIn()
   {
	   try {
		   wait.until(ExpectedConditions.visibilityOf(sighbutton));
		   sighbutton.click();
	       } 
	   catch (ElementClickInterceptedException e) 
	       {
		   js.executeScript("arguments[0].click()",sighbutton);
	
	       }
    
   }
}
