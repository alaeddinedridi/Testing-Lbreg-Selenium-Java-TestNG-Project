package utils;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

/**
 *  This is used to listen to test results and put test results in extent report
 */
public class ExtentReportTestListener extends ExtentManager implements ITestListener {

	
	public void onTestStart(ITestResult result) {
		test = extent.createTest(result.getName());
	}

	public void onTestSuccess(ITestResult result) {
		if (result.getStatus() == ITestResult.SUCCESS) {
			test.log(Status.PASS, "Pass Test case is: " + result.getName());
		}
	}

	public void onTestFailure(ITestResult result) {
		if (result.getStatus() == ITestResult.FAILURE) {
			test.log(Status.FAIL,
					MarkupHelper.createLabel(result.getName() + " - Test Case Failed", ExtentColor.RED));
			test.log(Status.FAIL,
					MarkupHelper.createLabel(result.getThrowable() + " - Test Case Failed", ExtentColor.RED));
		
			try {
	    		
				String dateName = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());
				System.out.println("this is the date name : "+dateName+ " "+ webDriver);
				TakesScreenshot takesScreenshot = (TakesScreenshot) webDriver;
				System.out.println("this is the screenshot: "+takesScreenshot);
				File source = takesScreenshot.getScreenshotAs(OutputType.FILE);
				String destination = "src\\main\\resources\\screenshots\\" + result.getName() + "_" + dateName + ".png";
				FileUtils.copyFile(source, new File(destination));
				// This new path for jenkins
				String newImageString = System.getProperty("user.dir")+"\\src\\main\\resources\\screenshots\\" + result.getName() + "_"
						+ dateName + ".png";
				
				test.fail("ScreenShot is Attached", MediaEntityBuilder.createScreenCaptureFromPath(newImageString).build());
			
			} catch (IOException e) {
				e.printStackTrace();
			
			}
		}
	}

	public void onTestSkipped(ITestResult result) {
		if (result.getStatus() == ITestResult.SKIP) {
			test.log(Status.SKIP, "Skipped Test case is: " + result.getName());
		}
	}

	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		// TODO Auto-generated method stub
	}

	public void onStart(ITestContext context) {
		// TODO Auto-generated method stub

	}

	public void onFinish(ITestContext context) {
		// TODO Auto-generated method stub
	}
}