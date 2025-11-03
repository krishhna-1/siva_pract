package com.qa.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.qa.base.BaseTest;
import com.qa.constants.AppConstants;



public class LoginPageTest extends BaseTest{
	@Test
	public void loginPageTest() {
	String acctualTitle=lp.getLoginPageTitle();
	Assert.assertEquals(acctualTitle,AppConstants.LOGIN_PAGE_TITLE);
	}
	@Test
	public void loginPageURLTest() {
		String acctualURL=lp.getLoginPageURL();
		Assert.assertTrue(acctualURL.contains(AppConstants.LOGIN_PAGE_FRACTION_URL));
	}
	@Test
	public void forgotPwdLinkExistsTest() {
		Assert.assertTrue(lp.isForgotPwdLinkExists());
	}
	@Test(priority = Integer.MAX_VALUE)
	public void loginTest() {
		String accTitle=lp.doLogin(prop.getProperty("uid"),
				prop.getProperty("pwd"));
		Assert.assertEquals(accTitle,AppConstants.MY_ACCOUNT_PAGE_TITLE);
	}
	

}
