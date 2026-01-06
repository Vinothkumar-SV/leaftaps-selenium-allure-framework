package com.leaftaps.testcases;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.framework.testng.api.base.ProjectSpecificMethods;
import com.leaftaps.pages.LoginPage;

import io.qameta.allure.Description;
import io.qameta.allure.Owner;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import io.qameta.allure.testng.Tag;

public class TC002_VerifyLogout extends ProjectSpecificMethods{
	
	  @BeforeTest
	    public void setData() {
	        excelFileName = "Login";
	    }

	    @Test(
	        dataProvider = "fetchData",
	        description = "Verify Logout functionality with positive data"
	    )
	    @Story("Valid Logout")
	    @Severity(SeverityLevel.CRITICAL)
	    @Owner("Vinothkumar")
	    @Tag("Smoke")
	    @Description("Verify Logout functionality after successful login")
	public void runLogout(String uname,String pass) {
	LoginPage lp=new LoginPage();
	lp.enterUsername(uname).enterPassword(pass).clickLogin().clickLogOut();
	}

}
