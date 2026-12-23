package introduction;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class countrowsandcolsintable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		
		JavascriptExecutor je = (JavascriptExecutor) driver;
		je.executeScript("window.scrollBy(0,400)");
		
		//cols
		System.out.println("the no.of cols are : " + driver.findElements(By.xpath("//table[@class='table-display']/tbody/tr/th")).size());
		
		//rows 
		
		
		System.out.println("the no.of rows are :" + driver.findElements(By.xpath("//table[@class='table-display']/tbody/tr")).size());  
		
		//to print data in 2nd row,
		
		List<WebElement> values = driver.findElements(By.xpath("//table[@class='table-display']/tbody/tr[3]/td"));

		  for(int i=0;i<3;i++)
		  {
		
			 System.out.print(values.get(i).getText()+" " );
		
		
		  }
		  

	}

}
