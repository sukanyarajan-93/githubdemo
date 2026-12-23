package introduction;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SCOPE {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
    WebDriver driver = new ChromeDriver();
    
    driver.get("https://rahulshettyacademy.com/AutomationPractice/");
    System.out.println(driver.findElements(By.tagName("a")).size());
    System.out.println(driver.findElements(By.tagName("iframe")).size());
    WebElement minidriver = driver.findElement(By.id("gf-BIG"));
   System.out.println( minidriver.findElements(By.tagName("a")).size());
    
    WebElement coldriver = minidriver.findElement(By.xpath("//table/tbody/tr/td[1]/ul"));
    System.out.println(coldriver.findElements(By.tagName("a")).size());
    
    for (int i=1;i<coldriver.findElements(By.tagName("a")).size();i++)
    {
    	String linkinnewtab = Keys.chord(Keys.CONTROL,Keys.ENTER);
    	coldriver.findElements(By.tagName("a")).get(i).sendKeys(linkinnewtab);
    	Thread.sleep(5000);
    	
    	
    }
    Set<String> wid = driver.getWindowHandles();
    Iterator<String> it = wid.iterator();
    
    while(it.hasNext())
    {  
    	driver.switchTo().window(it.next());
    	System.out.println(driver.getTitle());
   	
	}

}
}

