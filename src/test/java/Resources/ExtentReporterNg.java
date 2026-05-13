package Resources;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReporterNg {
	
	ExtentReports reports;
	ExtentSparkReporter reporter;
	
	
	public ExtentReports getReportObject() {
		//Extendsreports    ExtentsSparkReporter
		
		String path=System.getProperty("user.dir")+"//reports//"+"index.html";
		
		reporter=new ExtentSparkReporter(path);
		reporter.config().setReportName("Web Automation Result");
		reporter.config().setDocumentTitle("Test Result");
		
		reports = new ExtentReports();
		reports.attachReporter(reporter);
		reports.setSystemInfo("Tester", "Aditya Singh");
		reports.createTest(path);
		return reports;
		
		}

}
