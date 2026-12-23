package introduction;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class sumfromtableassignment {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		
		JavascriptExecutor je = (JavascriptExecutor) driver;
		je.executeScript("window.scrollBy(0,400)");
		
		List<WebElement> prices = driver.findElements(By.xpath("//table[@class='table-display']/tbody/tr/td[3]"));
		
		int sum =0;
		
		 for ( int i = 0; i<prices.size(); i++)
		 {
			sum = sum + Integer.parseInt(prices.get(i).getText());
			 
		 }
		
		System.out.println(sum);

	}

}
