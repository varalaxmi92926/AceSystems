package Com_Ace_TestCases;


	
	import java.io.File;
	import java.io.IOException;
	import java.text.SimpleDateFormat;
	import java.time.Duration;
	import java.util.Date;
	import java.util.ResourceBundle;
	import java.util.logging.Logger;

	import org.apache.commons.io.FileUtils;
	import org.apache.log4j.PropertyConfigurator;
	import org.openqa.selenium.OutputType;
	import org.openqa.selenium.TakesScreenshot;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.openqa.selenium.firefox.FirefoxDriver;
	import org.testng.annotations.*;
	import org.testng.annotations.Parameters;



		public class Ace_BaseClass {	
		public static WebDriver driver;
		public ResourceBundle rb;
		public Logger log;
		
		@BeforeSuite
		@Parameters({"browser","URL"})
		public void openApplication(String br, String url) {
			
			if(br.equals("chrome")) {
				driver = new ChromeDriver();
			}
			else if(br.equals("firefox")) {
				driver = new FirefoxDriver();
			}
			
			driver.get(url);
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			driver.manage().window().maximize();
			
			rb = ResourceBundle.getBundle("Testdata");
			
			log = Logger.getLogger("Acesystems");
			PropertyConfigurator.configure("log4j.properties");
			
		}
		
		public String capturescreenshot(String tname) {
			
			String Timestamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
			TakesScreenshot screenshot = (TakesScreenshot)driver;
			File src =  screenshot.getScreenshotAs(OutputType.FILE);
			String Target = System.getProperty("user.dir")+"\\screenshots\\"+tname+"_"+Timestamp +".png";
			
			try {
				FileUtils.copyFile(src, new File(Target));
			} catch (Exception e) {
				
				e.getMessage();
			}
			return Target;
		}
		
		@AfterSuite
		public void closeApplication() {
			driver.close();
		}

	}


