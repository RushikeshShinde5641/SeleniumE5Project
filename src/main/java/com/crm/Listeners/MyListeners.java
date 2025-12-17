package com.crm.Listeners;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.crm.Base.BaseClass;



public class MyListeners extends BaseClass implements ITestListener{
	public static ExtentTest test =null;
	public static ExtentReports report=null;
	public static ExtentSparkReporter spark =null;
	@Override
	public void onTestStart(ITestResult result) {
		String name = result.getMethod().getMethodName();
	Reporter.log(name+" onTestStart",true);
	test = report.createTest(name);
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		String name = result.getMethod().getMethodName();
		Reporter.log(name+" onTestSuccess",true);
		test.log(Status.PASS,name+"is Pass");
		//test.log(Status.INFO, message+" is Enabled");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		String date = LocalDateTime.now().toString().replace(':', '-');
		String name = result.getMethod().getMethodName();
	//	String dynamic_name = name+" "+date;
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		Reporter.log(name+" onTestFailure",true);
		TakesScreenshot ts = (TakesScreenshot) driver;
		String from = ts.getScreenshotAs(OutputType.BASE64);
		test.addScreenCaptureFromBase64String(from);
		test.log(Status.FAIL,name+"is Fail");
		
	   //	test.log(Status.INFO, message+" Failed");
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		String name = result.getMethod().getMethodName();
		Reporter.log(name+" onTestSkipped",true);
		test.log(Status.SKIP,name+"is Pass");
		//test.log(Status.INFO, message+" Get Skipped");
		
	}

	@Override
	public void onStart(ITestContext context) {
		Reporter.log("ontStart",true);
		//Extends Sparks Reports
		spark= new ExtentSparkReporter(".\\src\\test\\resources\\Reports\\OrangeHRM.html");
		//configuration
		spark.config().setDocumentTitle("OrangeHRM");
		spark.config().setReportName("Rushikesh");
		spark.config().setTheme(Theme.DARK);
		//extends Report
		report = new ExtentReports();
		// set System Configuration
		report.setSystemInfo("System Brand", "HP");
		report.setSystemInfo("OS", "Windows - 11");
		report.setSystemInfo("Browser", "Chrome -1313");
		//attach spark to reporter
		report.attachReporter(spark);
		
	}

	@Override
	public void onFinish(ITestContext context) {
		Reporter.log("onFinish",true);
		report.flush();
	}

}