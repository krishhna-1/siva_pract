package com.qa.base;

import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

import com.qa.factory.DriverFactory;
import com.qa.pages.LoginPagge;

public class BaseTest {
	protected WebDriver driver;
	DriverFactory df;
	protected Properties prop;
	protected LoginPagge lp;
	@BeforeTest
	public void setup() {
		df=new DriverFactory();
		prop=df.initProp();
		driver=df.initDriver(prop);
		lp=new LoginPagge(driver);
	}
	@AfterTest
	public void tearDown() {
		driver.quit();
	}

}
