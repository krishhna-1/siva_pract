package com.qa.factory;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

import com.qa.errors.ErrorConstants;
import com.qa.exceptions.BrowserExceptions;

public class DriverFactory {
	protected WebDriver driver;
	Properties prop;
	public WebDriver initDriver(Properties prop) {
		String browser=prop.getProperty("browser");
		System.out.println("browser is "+browser);
		switch (browser.toLowerCase().trim()) {
		case "chrome":
			driver=new ChromeDriver();
			break;
		case "firefox":
			driver=new ChromeDriver();
			break;
		case "edge":
			driver=new EdgeDriver();
			break;
		default:
			System.out.println(ErrorConstants.BROWSER_EXCEPTION_MSG+
					browser+" is provided ");
			throw new BrowserExceptions(ErrorConstants.BROWSER_EXCEPTION_MSG);
		}
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.get(prop.getProperty("url"));
		return driver;
	}
	
	
	public Properties initProp() {
		prop=new Properties();
		try {
			FileInputStream fis=new FileInputStream(".\\src\\test\\Configs\\config.properties");
			prop.load(fis);
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
		return prop;
		
	}

}
