package introduction;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class dropdown2 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
     WebDriver driver = new ChromeDriver();
     
     driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
     
     driver.findElement(By.id("divpaxinfo")).click();
     
     Thread.sleep(2000);
     
     System.out.println( driver.findElement(By.id("divpaxinfo")).getText());
     
     int i=1; 
     while(i<5)
     { 
    	
	   driver.findElement(By.id("hrefIncAdt")).click();
    	 i++;
    	 
     }
     
     Assert.assertEquals(driver.findElement(By.id("divpaxinfo")).getText(),"5 Adult");
 
    System.out.println( driver.findElement(By.id("divpaxinfo")).getText());
    
		
	}   
	
}
