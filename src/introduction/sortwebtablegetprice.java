package introduction;

import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class sortwebtablegetprice {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/offers");
		 driver.findElement(By.xpath("//thead/tr/th[1]")).click();
		  List<String> vegpr;
		do{
			
		
		     List<WebElement> vegname = driver.findElements(By.xpath("//tbody/tr/td[1]"));
		
	         vegpr =    vegname.stream().filter(s->s.getText().contains("Potato")).map(s->vegprice(s)).collect(Collectors.toList());
		     vegpr.forEach(s->System.out.println(s));
		     
		     if(vegpr.size()<1)
		     { 
		    	 driver.findElement(By.xpath("//a[@aria-label='Next']")).click();
		    	 
		     }
		     
		}while(vegpr.size()<1);   

	}
	
	
	public static String vegprice(WebElement s)
	{   
		String pr = s.findElement(By.xpath("following-sibling::td[1]")).getText();
		
		return pr;
	}

}
