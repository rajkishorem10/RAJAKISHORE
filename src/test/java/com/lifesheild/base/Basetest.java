package com.lifesheild.base;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import com.lifesheild.basepage.Basepage;


public class Basetest extends Basepage
{  
	@BeforeClass
	public void setup()
	{
		driver=new ChromeDriver();
		Reporter.log("execution happening in :"+properties.getProperty("browser"),true);
		Reporter.log("execution happening in :"+properties.getProperty("environment"),true);
		driver.manage().window().maximize();
		driver.get(properties.getProperty("url"));
	}

	@AfterClass
	public void teardown()
	{
		driver.quit();
	}
} 