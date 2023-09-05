package utils;

import java.io.IOException;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;


public class ExtentManager {
	
	public static ExtentSparkReporter spark;
	public static ExtentReports extent;
	public static ExtentTest test;
	public static WebDriver webDriver;
	
	public static void setExtent() throws IOException {
		
		
		extent = new ExtentReports();
		spark = new ExtentSparkReporter(System.getProperty("user.dir")+"/test-output/ExtentReport/"+"MyReport.html");
		extent.attachReporter(spark);
		
		
	
//		htmlReporter.loadXMLConfig(System.getProperty("user.dir")+"/src/test/resources/configuration/extent-config.xml");
		spark.config().setDocumentTitle("Reglisse Automation Report");
		spark.config().setReportName("Reglisse Automation Report");
		spark.config().setTheme(Theme.DARK);
		
		
		
		System.out.println("inside setextent");
		
		extent.setSystemInfo("HostName", "MyHost");
		extent.setSystemInfo("ProjectName", "Reglisse Automation");
		extent.setSystemInfo("Tester", "Aladdin Dridi");
		extent.setSystemInfo("OS", "Win10");
		extent.setSystemInfo("Browser", "Chrome");
	}
	
	public static void endReport() {
		extent.flush();
	}
	
	public static void setDriver(WebDriver driver) {
		webDriver=driver;
	}
}