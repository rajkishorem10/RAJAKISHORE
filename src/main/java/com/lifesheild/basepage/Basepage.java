package com.lifesheild.basepage;

import java.io.FileInputStream;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.lifesheild.utilities.hasmap_credential;

public class Basepage extends hasmap_credential
{
	public static WebDriver driver;
	protected WebDriverWait wait;
	protected JavascriptExecutor js;
	protected FileInputStream fis;
	protected Properties properties;

	public Basepage()
	{
		try
		{
			properties=new Properties();
			fis=new FileInputStream("./src/main/resources/properties/config.properties");
			properties.load(fis);
		}
		catch(Exception e)
		{
			throw new RuntimeException("Unable to load config.properties");
		}
	}

	public Basepage(WebDriver driver)
	{
		this();
		wait=new WebDriverWait(driver, Duration.ofSeconds(10));
		js=(JavascriptExecutor)driver;
		PageFactory.initElements(driver, this);

	}
	public void selectVisibleTextFromDropdown(WebElement ele,String text)
	{
		Select select=new Select(ele);
		select.selectByVisibleText(text);
	}
}