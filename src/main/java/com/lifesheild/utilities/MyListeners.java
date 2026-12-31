package com.lifesheild.utilities;

import java.io.File;
import java.util.Calendar;
import java.util.Date;


import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.lifesheild.basepage.Basepage;

public class MyListeners implements ITestListener
{

	@Override
	public void onTestFailure(ITestResult result) 
	{
		TakesScreenshot ts=(TakesScreenshot)Basepage.driver;
		File srcFile=ts.getScreenshotAs(OutputType.FILE);
		try 
		{
			String methodName=result.getName();
			Date date=Calendar.getInstance().getTime();
			String time=date.toString().replace(":", "-");
			FileHandler.copy(srcFile, new File("./failedscreenShot/"+methodName+time+".png"));
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		
	}
   
}
