package introduction;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class explicitwaitassignment {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		WebDriverWait w = new WebDriverWait(driver,Duration.ofSeconds(5));
		
		
		
		//entering login credentials
		driver.get("https://rahulshettyacademy.com/loginpagePractise/");
		driver.findElement(By.name("username")).sendKeys("rahulshettyacademy");
		driver.findElement(By.id("password")).sendKeys("Learning@830$3mK2");
		driver.findElement(By.xpath("//span[text()=' User']")).click();
	
		w.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[@id='okayBtn']")));
		driver.findElement(By.xpath("//button[@id='okayBtn']")).click();
		
		
		WebElement sd = driver.findElement(By.xpath("//select[@class='form-control']"));
		Select dropdown = new Select(sd);
		dropdown.selectByValue("consult");
		driver.findElement(By.cssSelector("input[id='terms']")).click();
		driver.findElement(By.id("signInBtn")).click();
		w.until(ExpectedConditions.urlMatches("https://rahulshettyacademy.com/angularpractice/shop"));
		
		//shopping all mobile products on the page
		
		List<WebElement> items = driver.findElements(By.xpath("//h4[@class='card-title']"));
		
		 for(int i=0; i< items.size();i++)
		  {
			    	driver.findElements(By.xpath("//button[@class='btn btn-info']")).get(i).click();    	
	      }
			    
		 driver.findElement(By.xpath("//a[@class='nav-link btn btn-primary']")).click(); 
		 
		 w.until(ExpectedConditions.visibilityOfElementLocated(By.className("btn btn-success")));
		driver.findElement(By.className("btn btn-success")).click();
		

	}

}
