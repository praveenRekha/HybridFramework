package utilitities;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

public class myListner implements ITestListener {
	



	ExtentReports extentReports;
	ExtentTest extent;
	@Override
	public void onStart(ITestContext context) {
		extentReports = reports.generateReports();
	}
	@Override
	public void onTestStart(ITestResult result) {
		extent=extentReports.createTest(result.getName());
		extent.log(Status.INFO,result.getName()+"Started Excecution");
		 
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		extent.log(Status.PASS,result.getName()+"Test is Passed");
		
	}

	@Override
	public void onTestFailure(ITestResult result) {
		WebDriver driver = null;
	   try {
		 driver = (WebDriver)result.getTestClass().getRealClass().getDeclaredField("driver").get(result.getInstance());
	   } catch (IllegalArgumentException | IllegalAccessException | NoSuchFieldException | SecurityException e) {
		
		e.printStackTrace();
	   }
	   String path = null;
	try {
		path =Base.takeScrenShot(driver,result.getName());
	} catch (IOException e) {
		
		e.printStackTrace();
	}
	   extent.addScreenCaptureFromPath(path);
		extent.log(Status.INFO,result.getThrowable());
		extent.log(Status.FAIL,result.getName()+"Test Got Failed");
		
		
		      

		   
	}

		
		


	@Override
	public void onTestSkipped(ITestResult result) {
		extent.log(Status.INFO,result.getThrowable());
		extent.log(Status.SKIP,result.getName()+"Test got Skiped");
	}

	

	@Override
	public void onFinish(ITestContext context) {
		
		extentReports.flush();
		String pathFile=System.getProperty("user.dir")+"//Reports//spark.html";
		File extentReport=new File(pathFile);
		try {
			Desktop.getDesktop().browse(extentReport.toURI());
		} catch (IOException e) {
			
			e.printStackTrace();
		}
	}
   

}
