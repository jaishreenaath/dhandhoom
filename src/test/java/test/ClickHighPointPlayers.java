package test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

import javax.swing.JScrollBar;

import org.apache.commons.io.FileSystemUtils;
import org.bouncycastle.asn1.x509.Holder;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class ClickHighPointPlayers extends Base{
	
	@BeforeTest
	public void start()
	{
		
		browserlaunch();
		
		startreport();
		
	}
	
	@AfterTest
	public void stop()
	{
		stopreport();
	}
	
	
	public void log()
	{
		hold(2000);
		
		url("https://new.demozab.com/dhandhoom/userpanel/signin");
		
		hold(2000);
		
		sendkey(id("email"), "kishorefd@mailinator.com");
		
		hold(1000);
		
		cli(id("submit"));
		
		hold(18000);
		
		cli(xpath("//button[.='Submit']"));
		
		hold(5000);
		
		sendkey(xpath("//input[@placeholder='Enter 10-digit number']"), "8870631414");
		
		hold(1000);
		
		cli(id("terms-agreement"));
		
		hold(1000);
		
		cli(xpath("//button[.='Continue']"));
		
		hold(20000);
		
		cli(xpath("//button[.='Submit']"));
		
		hold(5000);
		
		cli(xpath("//ul//li//a//div[.='Upcoming Matches']"));
	
	}
	
	@Test(priority = 0,enabled = false)
	public void gethighvalueplayers()
	{
		
		log();
			
		hold(3000);
		
		cli(xpath("//table[@id='table1']//tbody//tr/td//b[contains(.,'Salem Spartans vs Chep...')]"));
		
		hold(5000);
		
		List<Double> li = new ArrayList<Double>();

		List<WebElement> all = driver.findElements(By.xpath("(//table)[2]//td[3]"));
			
		for (WebElement a : all) {
				
			String text = a.getText();
				
			li.add(Double.parseDouble(text));				
			
		}
		
		System.out.println(li);
		
		Collections.sort(li);
		
		System.out.println(li);
		
		hold(2000);
		
		if (xpath("//div//a[@class='nav-link active']").getText().equalsIgnoreCase("wk")) 
		{
			
			System.out.println("Wicket keeper need to be select here");
			
			for (int i = li.size(); i>3; i--) {
				
				System.out.println(li.get(i));
				
			}
			
		}

		String vv = String.valueOf(li.get(4));

		cli(xpath("(//table//tbody)[2]//td[text()='" + vv + "']//following-sibling::td//button"));
		
		hold(2000);
		
		String pname = xpath("(//table//tbody)[2]//td[text()='"+vv+"']//following-sibling::td//button//parent::td//preceding-sibling::td//div[2]").getText();
		
		String[] split = pname.split(" ");
		
		for (int i = 0; i < split.length; i++) {
			
			System.out.println(split[i]);
			
		}

	}
	
	
	@Test(priority = 1)
	public void batsmenHighvalueplayer()
	{
		
		log();
		
		hold(3000);
		
		cli(xpath("//table[@id='table1']//tbody//tr/td//b[contains(.,'Salem Spartans vs Chep...')]"));
		
		hold(5000);
		
		cli(xpath("//div[@class='nav-tabs tabbanner nav nav-pills']//div[2]"));
		
		hold(2500);
		
		List<Double> li = new ArrayList<>();
		
		List<WebElement> allplayerpoints = driver.findElements(By.xpath("(//table)[3]//td[3]"));
		
		for (WebElement playerpoint : allplayerpoints) 
		{
			
			li.add(Double.valueOf(playerpoint.getText()));
			
		}
		
		//System.out.println(li);
		
		Collections.sort(li);
		
		//System.out.println(li);
		
		hold(1500);
		
		double bb = li.size()-4;
		
		JavascriptExecutor js= (JavascriptExecutor)driver;
		
		js.executeScript("window.scrollBy(0,300)");
		
		hold(2500);
		
		for (int i = li.size()-1; i >=bb; i--) {
			
		//	System.out.println(li.get(i));
			
			String valueOf = String.valueOf(li.get(i));

			hold(1000);
			
			cli(xpath("(//table)[3]//tbody//td[text()='" + valueOf + "']//following-sibling::td//button//i"));
			
			hold(1000);
			
			String[] split = xpath("(//table)[3]//tbody//td[text()='"+valueOf+"']//following-sibling::td//button//parent::td//preceding-sibling::td//div//div[2]").getText().split(" ");
			
			System.out.println(Arrays.toString(split));
			
			System.out.println(split[0]+" "+split[1]+" :"+li.get(i));
		
		}
		
	}

}
