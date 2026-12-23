package introduction;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class Calenderui {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver(); 
	    driver.get("https://rahulshettyacademy.com/seleniumPractise/#/offers");
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5000));
	    String[] date = {"0","6","16","2027"};
	    
	    String day = "16";
	    String month = "6";
	    String year = "2027";
	     
	    
	    driver.findElement(By.cssSelector(".react-date-picker__inputGroup")).click();
	   
	    driver.findElement(By.cssSelector(".react-calendar__navigation__label")).click();
	    
	    driver.findElement(By.cssSelector(".react-calendar__navigation__label")).click();
	    
	    driver.findElement(By.xpath("//button[text()='"+year+"']")).click();
	        
	    driver.findElements(By.cssSelector(".react-calendar__tile")).get(Integer.parseInt(month)-1).click();
	    driver.findElement(By.xpath("//abbr[text()='"+day+"']")).click();
	    
	    List<WebElement> l1 =  driver.findElements(By.xpath("//div[@class='react-date-picker__inputGroup'] //input"));
	    
	    for(int i=1;i<l1.size();i++)
	    { 
	    	
	    	Assert.assertEquals(l1.get(i).getAttribute("value"), date[i]);
	    	
	    }
	    
	    
	 
	    
	    
	    
	    
	  
        
		
		
	}

}
