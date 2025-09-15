package com.tutorialsninja.qa.base;

import java.io.File;
import java.io.FileInputStream;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.tutorialsninja.qa.utils.Utilities;

public class Base {
	
	 WebDriver driver;
	 public Properties prop;
	 public Properties dataProp;
	 
	 public  Base() //loadPropertiesFile idhi peti call cheyochu ledha ledha constructor ni petti call cheyochu child class nunchi super() vadi
	 {
		 prop=new Properties();
		 File propFile=new File(System.getProperty("user.dir")+"\\src\\main\\java\\com\\tutorilasninja\\qa\\config\\config.properties");
		
		 dataProp=new Properties();
		 File dataPropFile=new File(System.getProperty("user.dir")+"\\src\\main\\java\\com\\tutorialsninja\\qa\\testdata\\testdata.properties");
		 
		 try {
			 FileInputStream datafis=new FileInputStream(dataPropFile);
			 dataProp.load(datafis);
		 }
		 catch(Throwable e)
		 {
			 e.printStackTrace();
		 }
		 try {
		 FileInputStream fis=new FileInputStream(propFile);
		 prop.load(fis);
		 }catch(Throwable e)
		 {
			 e.printStackTrace();
		 }
	 }
	 
	public WebDriver initializeBrowserAndOpenApplicationURL(String browserName)
	{
		if(browserName.equalsIgnoreCase("chrome"))
		{
			driver=new ChromeDriver();
		}
		else if(browserName.equalsIgnoreCase("firefox"))
		{
			driver=new FirefoxDriver();
		}
		else if(browserName.equalsIgnoreCase("edge"))
		{
			driver=new EdgeDriver();
		}
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(Utilities.IMPLICIT_WAIT_Time));
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(Utilities.PAGE_LOAD_TIME));
		driver.manage().window().maximize();
		driver.get(prop.getProperty("url"));
		
		return driver;
	}

}
