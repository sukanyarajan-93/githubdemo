package introduction;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class selectcurrentdate {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		 WebDriver driver = new ChromeDriver();
		 driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		 driver.findElement(By.xpath("//input[@value='RoundTrip']")).click();
		 Assert.assertTrue( driver.findElement(By.xpath("//input[@value='RoundTrip']")).isSelected());
         System.out.println(driver.findElements(By.xpath("//input[@type='radio']")).size());
         driver.findElement(By.id("ctl00_mainContent_ddl_originStation1_CTXT")).click();
         driver.findElement(By.xpath("//div[@id='ctl00_mainContent_ddl_originStation1_CTNR'] //ul/li/a[@value='GOI']")).click();
         Thread.sleep(1000);
         driver.findElement(By.xpath("//div[@id='ctl00_mainContent_ddl_destinationStation1_CTNR'] //ul/li/a[@text='Pune (PNQ)']")).click();
	     driver.findElement(By.cssSelector(".ui-state-default.ui-state-active")).click();
	
	
	
	
	}

}

