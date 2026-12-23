package introduction;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class autosuggestiveassigment2 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		driver.findElement(By.xpath("//input[@id='autocomplete']")).sendKeys("uni");
		Thread.sleep(2000);
		List<WebElement> cnames = driver.findElements(By.xpath("//li[@class='ui-menu-item']/div"));

		
		for(WebElement c1:cnames)
		  {
			 if(c1.getText().equalsIgnoreCase("United Kingdom (UK)"))
			  { 
				 c1.click();
				 break;
			  }
			 
		  }
		Thread.sleep(3000);
		System.out.println(driver.findElement(By.id("autocomplete")).getAttribute("value"));
		
		
		

	}

}
