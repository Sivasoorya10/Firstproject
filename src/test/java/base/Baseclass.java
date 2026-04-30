package base;

import java.io.IOException;
import java.lang.reflect.Method;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import page.Cartpage;
import page.Checkoutpage;
import page.Homepage;
import page.Loginpage;
import utilities.Configreader;

public class Baseclass {
	public static WebDriver driver;
	public Loginpage sd;
	public Homepage hp;
	public Cartpage cb;
	public Checkoutpage co;
	public static ExtentSparkReporter reporter;
	public static ExtentTest test;
	public static ExtentReports extent;
	
	@BeforeTest
	public void setup()
	{
		reporter=new  ExtentSparkReporter("./Reports/saucereports.html");
		reporter.config().setDocumentTitle("Automationreport");
		reporter.config().setReportName("functional test");
		reporter.config().setTheme(Theme.DARK);
		extent=new ExtentReports();
		extent.attachReporter(reporter);
		extent.setSystemInfo("hostname","localhost");
		extent.setSystemInfo("os","windows10");
		extent.setSystemInfo("testername","sivasoorya");
		extent.setSystemInfo("browser name","chrome");
		driver=new ChromeDriver();
		driver.get(Configreader.getProperty("url"));
		driver.manage().window().maximize();
		co=new Checkoutpage(driver);
		}
	@AfterTest
	public void down() {
		extent.flush();
	}
	
	@AfterMethod
	public void browserclose(ITestResult result)throws IOException{
		if(result.getStatus()==ITestResult.FAILURE) {
			test.log(Status.FAIL,"test case failed is "+result.getName());
			test.log(Status.FAIL,"test case failed is "+result.getThrowable());
		}else if(result.getStatus()==ITestResult.SKIP){
			test.log(Status.SKIP,"test case skipped is "+result.getName());
			
		}
		else if(result.getStatus()==ITestResult.SUCCESS) {
			test.log(Status.PASS,"test case passed is "+result.getName());
		}
		
	}
	@BeforeMethod
	public void methd(Method meth) {
		test=extent.createTest(meth.getName());
    sd=new Loginpage(driver);
    hp=new Homepage(driver);
    cb=new Cartpage(driver);
    co=new Checkoutpage(driver);
	}
	
	
	@AfterTest
	public void teardown() {
	//driver.quit();
	}
	}




