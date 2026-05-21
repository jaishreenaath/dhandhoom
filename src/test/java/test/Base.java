package test;

import java.time.Duration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.jboss.aerogear.security.otp.Totp;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Base {

public static WebDriver driver;
	
	public static ExtentSparkReporter spark;
	
	public static ExtentReports extent;
	
	String otp;
	
	public static Map<String, String> map = new HashMap<String, String>();
	
	public static JavascriptExecutor js;
	
	public static void details()
	{
		
		map.put("Project", "BAE Token");
		
		map.put("Tester", "Jaishreenaatth");
		
		map.put("OS", "Windows");
		
	}
	
	public static void startreport()
	{
		
		details();
		
		 spark = new ExtentSparkReporter("./Reports/Basic.html");
		 
		 extent = new ExtentReports();
		 
		 extent.attachReporter(spark);
		 
		 extent.setSystemInfo("Project", "BAE Token" );
		 
		 extent.setSystemInfo("Tester Name", "Jaishreenaatth");
		
	}
	
	public static void stopreport()
	{
		extent.flush();
	}
	
	public static void browserlaunch()
	{
		
		if (driver==null) 
		{
			WebDriverManager.chromedriver().setup();
			
			ChromeOptions option = new ChromeOptions();
						
			option.addArguments("--start-maximized");
			
			 driver = new ChromeDriver(option);
			
		}				
		
	}
	
	public static void closebrowser()
	{
		
			if (driver!=null) 
			{		
				driver.close();
				
				 driver = null;			
			}
	}
	
	public static void url(String url)
	{
		
		driver.get(url);
		
	}
	
	public static void hold(int a)
	{
		try {
			Thread.sleep(a);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public static WebElement id(String text)
	{
		return driver.findElement(By.id(text));
	}
	
	public static WebElement name(String text)
	{
		return driver.findElement(By.name(text));
	}
	
	public static WebElement xpath(String text)
	{
		return driver.findElement(By.xpath(text));
	}
	
	public static void cli(WebElement ele)
	{

		ele.click();
		
	}
	
	public static void sendkey(WebElement ele, String text)
	{
		ele.sendKeys(text);
	}
	
	public static void jsscroll(WebElement ele)
	{
		js = (JavascriptExecutor)driver;
		
		js.executeScript("aruguments[0].scrollIntoView(true);", ele);
	}
	
	public static void jsscrollby(int n, int j) {
		
	    js = (JavascriptExecutor) driver;
	    
	    js.executeScript("window.scrollBy(arguments[0], arguments[1]);", n, j);
	    
	}
	
	public static void jsnewtab()
	{
		  js = (JavascriptExecutor) driver;
		  
		  js.executeScript("window.open();");
	}
	
	public static void jsclick(WebElement ele)
	{
		js = (JavascriptExecutor) driver;
		
		js.executeScript("arguments[0].click();", ele);
	}
	
	public static void sendkeyjs(WebElement ele, String value)
	{
		
		js = (JavascriptExecutor)driver;
		
		js.executeScript("arguments[0].value=arguments[1];", ele , value);
	}
	
	public static String generateOtp(String secretkey)
	{
		
		Totp t = new Totp(secretkey);
		
		return t.now();		
		
	}
	
	public static String screenshot()
	{
		TakesScreenshot tk = (TakesScreenshot)driver;
		
		return tk.getScreenshotAs(OutputType.BASE64);
				
	}
	
	public static void dropdown(WebElement ele, String value)
	{
		
		Select s = new Select(ele);
		
		List<WebElement> all = s.getOptions();
		
		for (WebElement one : all) {
			
			if (one.getText().equalsIgnoreCase(value)) 
			{
				
				one.click();
				
				break;
				
			}
			else {
				System.out.println("Entered text is not displayed in dropdown");
			}
			
		}
		
	}
	
		public String mailinator(String name) throws InterruptedException {
		
		hold(5000);

		driver.get("https://www.mailinator.com/");

		driver.manage().window().maximize();

		driver.findElement(By.name("search")).sendKeys(name);

		driver.findElement(By.xpath("//button[text()='GO']")).click();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		hold(10000);

		driver.findElement(By.xpath("(//table)[3]//tbody//tr[1]//td[3]")).click();

		Thread.sleep(5000);
 
		driver.switchTo().frame("html_msg_body");

		WebElement data = driver.findElement(By.xpath("//td[text()='Your Verification Code ']//span//b"));

		String val = data.getText();

		otp = val.replaceAll("^0-9", "");
		
		return otp;

	}
		
		public static void windows(int n)
		{
			Set<String> all = driver.getWindowHandles();
			
			List<String> li = new ArrayList<String>(all);
			
			driver.switchTo().window(li.get(n));
			
		}
		
	
}
