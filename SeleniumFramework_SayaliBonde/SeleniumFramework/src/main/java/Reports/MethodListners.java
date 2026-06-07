package Reports;

import org.testng.ITestContext;
import org.testng.ITestResult;
import org.testng.TestListenerAdapter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentHtmlReporter;
import com.aventstack.extentreports.reporter.configuration.ChartLocation;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import Pageframework.BaseTest;

public class MethodListners extends TestListenerAdapter{
    
    LogListner logListner= new LogListner(this.getClass().getSimpleName());
    
    public ExtentHtmlReporter htmlReporter;
    public ExtentReports extent;
    public ExtentTest logger;
    String foldername=LogListner.getfolderName();
    
	public void onTestStart(ITestResult result)
	{
		 logListner.logger.info("******** Test Started : "+result.getMethod().getMethodName()+" **********");
		 htmlReporter=new ExtentHtmlReporter(".//Log//"+foldername+"//myReport.html");
		 htmlReporter.loadXMLConfig(".//extent-config.xml");
		 
		  extent=new ExtentReports();
		  
		  extent.attachReporter(htmlReporter);
		  extent.setSystemInfo("Host name","localhost");
		  extent.setSystemInfo("Environemnt","QA");
		  
		  htmlReporter.config().setDocumentTitle("Automation"); // Tile of report
		  htmlReporter.config().setReportName("Automation Report"); // name of the report
		  htmlReporter.config().setTestViewChartLocation(ChartLocation.TOP); //location of the chart
		  htmlReporter.config().setTheme(Theme.STANDARD);
	}
	
	 public void onTestSuccess(ITestResult tr)
	 {
		 logger=extent.createTest(tr.getName()); 
		 logger.log(Status.PASS,MarkupHelper.createLabel(tr.getName(),ExtentColor.GREEN)); 
	 }
	
	public void onFinish(ITestContext context) {
		logListner.logger.info("******** Test Finished ********");
		extent.flush();
	}


	public void onTestSkipped(ITestResult tr)
	{
		System.out.println("Test Skip" +tr);
	}
	
	public void onTestFailure(ITestResult result) {
    	String methodName=result.getName().toString().trim();
    	logListner.logger.info("-------- Find the Failure Screenshoot under below folder-----------");
    	logListner.logger.info(".//Log//"+foldername);
    	BaseTest.takeScreenShot(methodName,foldername);
    }
	
	
	
	
}
