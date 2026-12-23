package introduction;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class actions {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.com");
		Actions act = new Actions(driver);
		//WebElement mpop= driver.findElement(By.xpath("//div[@id='nav-link-accountList']"));
		Thread.sleep(3000);
		
		
		//act.moveToElement(mpop).build().perform();
		act.moveToElement(driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']"))).click().keyDown(Keys.SHIFT).sendKeys("steelbottle").doubleClick().build().perform();
		//driver.findElement(By.xpath("//span[@id='nav-search-submit-text']")).click();
		
		
		act.moveToElement(driver.findElement(By.xpath("//div[@id='nav-link-accountList']"))).contextClick().build().perform();
		

	}

}
