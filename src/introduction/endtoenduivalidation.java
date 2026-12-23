package introduction;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class endtoenduivalidation {

	public static void main(String[] args) throws InterruptedException {
		
		
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		    driver.manage().window().maximize();
		    driver.get("http:google.com");
		    driver.navigate().to("https://rahulshettyacademy.com/dropdownsPractise/");
		   
		   //select trip
		    driver.findElement(By.xpath("//input[@value='OneWay']")).click();
		    
		  // select dep and arr city
		    driver.findElement(By.id("ctl00_mainContent_ddl_originStation1_CTXT")).click();
			driver.findElement(By.xpath("//a[@value='BLR']")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("//div[@id='ctl00_mainContent_ddl_destinationStation1_CTNR']  //ul/li/a[@value='MAA']")).click();
		
			// select curent date
			driver.findElement(By.cssSelector(".ui-state-default.ui-state-active")).click();
			
		// select no.of passengers
			driver.findElement(By.id("divpaxinfo")).click(); 
		     Thread.sleep(2000);
		     
		     
		     int i=1; 
		     while(i<5)
		     { 
		    	
			   driver.findElement(By.id("hrefIncAdt")).click();
		    	 i++;
		     }
		    // Assert.assertEquals(driver.findElement(By.id("divpaxinfo")).getText(),"5 Adult");
		   Thread.sleep(2000);  
		 // select currency
		     
		     WebElement dropdown = driver.findElement(By.id("ctl00_mainContent_DropDownListCurrency"));
		     Select sd = new Select(dropdown);
		     sd.selectByValue("AED");
		     
	// select chech boxes
		     driver.findElement(By.id("ctl00_mainContent_chk_IndArm")).click();
		     
		     Thread.sleep(2000);   
		// select search
		     driver.findElement(By.id("ctl00_mainContent_btn_FindFlights")).click();
		     
		     
		     
		     
		     
		     
		     
		    
		    
		    
		    
	}
	
	
	

}
