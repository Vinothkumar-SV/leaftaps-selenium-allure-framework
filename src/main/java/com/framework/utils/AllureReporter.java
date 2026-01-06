package com.framework.utils;

import com.framework.selenium.api.base.DriverInstance;

import io.qameta.allure.Allure;
import io.qameta.allure.Step;
import io.qameta.allure.model.Status;

public abstract class AllureReporter extends DriverInstance {

	public void reportStep(String desc, String status, boolean takeSnap) {
		switch (status.toLowerCase()) {
		case "pass":
			if (takeSnap) {
				passWithScreenshot(desc);
			} else {
				pass(desc);
			}
			break;

		case "fail":
			if (takeSnap) {
				failWithScreenshot(desc);
			} else {
				fail(desc);
			}
			break;

		case "warning":
			if (takeSnap) {
				warningWithScreenshot(desc);
			} else {
				warning(desc);
			}
			break;

		case "skipped":
			skip(desc);
			break;

		case "info":
			info(desc);
			break;

		default:
			info("UNKNOWN STATUS → " + desc);
		}
	}

	/*
	 * ========================= OVERLOADED METHOD (Default screenshot = true)
	 * =========================
	 */

	public void reportStep(String desc, String status) {
		reportStep(desc, status, true);
	}

	/*
	 * ========================= PASS =========================
	 */

	@Step("{desc}")
	public void pass(String desc) {
		Allure.step(desc, Status.PASSED);
	}

	public void passWithScreenshot(String desc) {
		Allure.step(desc, Status.PASSED);
		attachScreenshot();
	}

	/*
	 * ========================= FAIL =========================
	 */

	public void fail(String desc) {
		Allure.step(desc, Status.FAILED);
		throw new RuntimeException(desc);
	}

	public void failWithScreenshot(String desc) {
		Allure.step(desc, Status.FAILED);
		attachScreenshot();
		throw new RuntimeException(desc);
	}

	/*
	 * ========================= WARNING =========================
	 */

	public void warning(String desc) {
		Allure.step(desc, Status.BROKEN);
	}

	public void warningWithScreenshot(String desc) {
		Allure.step(desc, Status.BROKEN);
		attachScreenshot();
	}

	/*
	 * ========================= SKIP =========================
	 */

	public void skip(String desc) {
		Allure.step(desc, Status.SKIPPED);
	}

	/*
	 * ========================= INFO =========================
	 */

	@Step("{desc}")
	public void info(String desc) {
		// Informational step
	}

	/*
	 * ========================= SCREENSHOT ATTACHMENT =========================
	 */

	abstract public byte[] takeSnap();

	//
	public void attachScreenshot() {
		byte[] screenshot = takeSnap();
		Allure.getLifecycle().addAttachment("Screenshot", "image/png", "png", screenshot);
	}
}
