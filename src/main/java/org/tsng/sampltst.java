package org.tsng;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class sampltst {
	@Test
	private void tc1() {
		System.out.println("Test case1");

	}
	@Test
	private void tc9() {
		System.out.println("Test case9");

	}
	@Test
	private void tc5() {
		System.out.println("Test case5");

	}
	@BeforeMethod
	private void startdate() {
		System.out.println("Testcase starting date and Time ");

	}
	@AfterMethod
	private void enddate() {
		System.out.println("Testcase Ending date and time is ");

	}
	@BeforeClass
	private void launchbrowser() {
		System.out.println("Launchbrower");

	}
	@AfterClass
	private void closethebrowser() {
		System.out.println("close the browser");

	}
}
