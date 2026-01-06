package com.leaftaps.testcases;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.framework.testng.api.base.ProjectSpecificMethods;
import com.leaftaps.pages.FindLeadPage;
import com.leaftaps.pages.LoginPage;

import io.qameta.allure.Description;
import io.qameta.allure.Owner;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import io.qameta.allure.testng.Tag;

public class TC005_DeleteLead extends ProjectSpecificMethods {
	@BeforeTest
	public void setData() {
		excelFileName = "DeleteLead";
	}

	@Test(dataProvider = "fetchData", description = "Verify that the lead is created successfully")
	@Story("Create Lead")
	@Severity(SeverityLevel.CRITICAL)
	@Owner("vinothkumar")
	@Tag("Smoke")
	@Description("Verify that a new lead can be Deleted Suscessfully")

	public void automateDeleteLead(String uname, String pass, String firstName, String errorMsg) {
		String firstResultingLead = new LoginPage().enterUsername(uname).enterPassword(pass).clickLogin()
				.clickCrmsfaLink().clickLeadsLink().clickFindLead().enterLeadName(firstName).clickFindleadsButton()
				.getFirstResultingLead();

		new FindLeadPage().clickFirstResultingLead().clickDeleteLeadLink().clickFindLead()
				.enterLeadID(firstResultingLead).clickOnFindleadsButton().verifyErrorMsg(errorMsg);

	}

}
