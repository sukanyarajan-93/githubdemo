package introduction;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class webpagescrolling {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		JavascriptExecutor je = (JavascriptExecutor) driver;
		
		je.executeScript("window.scrollBy(0,300)");
		Thread.sleep(2000);
		je.executeScript("document.querySelector('.tableFixHead').scrollTop=2000");
		List<WebElement> amount = driver.findElements(By.xpath("//div[@class='tableFixHead']/table/tbody/tr/td[4]"));
		
		int Sum = 0;
		
		for(int i=0; i<amount.size();i++)
		{   
			
			Sum = Sum + Integer.parseInt(amount.get(i).getText());
		
		}

		System.out.println("the sum of amount is "+ Sum);
		
		int total = Integer.parseInt(driver.findElement(By.cssSelector(".totalAmount")).getText().split(": ")[1]);
		
		Assert.assertEquals(Sum, total);
		
	}

}
