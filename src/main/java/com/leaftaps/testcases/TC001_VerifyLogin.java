package com.leaftaps.testcases;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.framework.testng.api.base.ProjectSpecificMethods;
import com.leaftaps.pages.LoginPage;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Owner;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import io.qameta.allure.testng.Tag;

@Epic("LeafTaps Application")
@Feature("Login Feature")
public class TC001_VerifyLogin extends ProjectSpecificMethods {

	@BeforeTest
	public void setData() {
		excelFileName = "Login";
	}

	@Test(dataProvider = "fetchData", description = "Verify Login functionality with positive data")
	@Story("Valid Login")
	@Severity(SeverityLevel.CRITICAL)
	@Owner("vinothkumar")
	@Tag("Smoke")
	@Description("Verify Login functionality with valid username and password")
	public void runLogin(String uname, String pass) {

		reportStep("Launching Login Page", "info");

		LoginPage lp = new LoginPage();
		lp.enterUsername(uname).enterPassword(pass).clickLogin();

	}

}
