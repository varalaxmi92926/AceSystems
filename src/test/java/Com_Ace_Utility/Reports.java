package Com_Ace_Utility;


	import java.text.SimpleDateFormat;
	import java.util.Date;

	import org.testng.ITestContext;
	import org.testng.ITestListener;
	import org.testng.ITestResult;

	import com.aventstack.extentreports.ExtentReports;
	import com.aventstack.extentreports.ExtentTest;
	import com.aventstack.extentreports.Status;
	import com.aventstack.extentreports.markuputils.ExtentColor;
	import com.aventstack.extentreports.markuputils.MarkupHelper;
	import com.aventstack.extentreports.reporter.ExtentSparkReporter;
	import com.aventstack.extentreports.reporter.configuration.Theme;

	import Com_Ace_TestCases.Ace_BaseClass;

	public class Reports implements ITestListener{
		
		
			public ExtentSparkReporter report;
	
			public ExtentReports extent;
			
			public ExtentTest test;
			
			public void onStart(ITestContext tr) {
				
				String timestamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
				String repname= "Ace_Signin "+timestamp +".html";
			
				report = new ExtentSparkReporter("C:\\Users\\Admin\\eclipse-workspace\\Acesystems\\ExtentReport\\" + repname);
				report.config().setReportName("AceSystems");
				report.config().setDocumentTitle("Ace signin Functionality");
				report.config().setTheme(Theme.STANDARD);
				
				extent = new ExtentReports();
				extent.attachReporter(report);
				extent.setSystemInfo("UserName", "VaraLaxmi");
				extent.setSystemInfo("OS", "Windows");
				extent.setSystemInfo("Browser", "Chrome");
				extent.setSystemInfo("Environment", "QA Environment");
				extent.setSystemInfo("HostName", "Local Host");
				
			}
			
			public void onTestSuccess(ITestResult tr) {
				test = extent.createTest(tr.getName());
				test.log(Status.PASS, MarkupHelper.createLabel(tr.getName(), ExtentColor.GREEN));
			}
			
			public void onTestFailure(ITestResult tr) {
				test = extent.createTest(tr.getName());
				test.log(Status.FAIL, MarkupHelper.createLabel(tr.getName(), ExtentColor.RED));
				try {
				 String img= new Ace_BaseClass().capturescreenshot(tr.getName());
				 test.addScreenCaptureFromPath(img);
				}
				catch(Exception e) {
					e.printStackTrace();
				}
			}
			
			public void onTestSkipped(ITestResult tr) {
				test = extent.createTest(tr.getName());
				test.log(Status.SKIP, MarkupHelper.createLabel(tr.getName(), ExtentColor.YELLOW));
			}

			public void onFinish(ITestContext context) {	
				extent.flush();			
			}
			
	}
	


