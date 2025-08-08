package properiesFiles;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReporterNG {
	
    public static ExtentReports getReportObject() {
    	// ExtentsReports ,ExtentssparkReports
    			String path=System.getProperty("user.dir")+"//reports//index.html";
    			  ExtentSparkReporter reporter = new ExtentSparkReporter(path);
    			  reporter.config().setReportName("Prem Automation Report");
    			  reporter.config().setDocumentTitle("Testing Results");
    			  
    			  ExtentReports extent=new ExtentReports();
    			  extent.attachReporter(reporter);
    			  extent.setSystemInfo("Tester", "Premraj");
    			  return extent;
    }
}
