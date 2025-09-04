package utilitities;

import java.io.File;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class reports {
	public static ExtentReports generateReports() {
		ExtentReports report=new ExtentReports();
		File file=new File("./Reports//spark.html");
		ExtentSparkReporter spark = new ExtentSparkReporter(file);
		report.attachReporter(spark);
		
		spark.config().setTheme(Theme.DARK);
		spark.config().setDocumentTitle("Simple Automation Report");
		spark.config().setReportName("OrangeHrm Report");
		spark.config().setTimeStampFormat("dd-mm-yy");
		
		report.setSystemInfo("name", "praveen");
		report.setSystemInfo("url", "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		return report;
	}

}
