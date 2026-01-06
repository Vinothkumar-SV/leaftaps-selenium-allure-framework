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

public class TC003_CreateLead extends ProjectSpecificMethods {

	@BeforeTest
	public void setData() {
		excelFileName = "CreateLead";
	}

	@Test(dataProvider = "fetchData", description = "Verify that the lead is created successfully")
	@Story("Create Lead")
	@Severity(SeverityLevel.CRITICAL)
	@Owner("vinothkumar")
	@Tag("Smoke")
	@Description("Verify that a new lead can be created with valid data")
	public void automateCreateLead(String uname, String pass, String compantName, String firstName, String lastName) {
		LoginPage lp = new LoginPage();
		lp.enterUsername(uname)
		.enterPassword(pass).clickLogin()
		.clickCrmsfaLink().clickLeadsLink()
				.clickCreateLeadLink().enterCompanyName(compantName).enterFirstName(firstName).enterLastName(lastName)
				.clickCreateLeadButton().verifyFirstName(firstName);
	}

}
