package introduction;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class childwindow {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/loginpagepractise/#");
		driver.findElement(By.className("blinkingText")).click();
		Set <String> wid = driver.getWindowHandles();
		Iterator<String> it = wid.iterator();
	    String pid= it.next();
	    String cid = it.next();
	    driver.switchTo().window(cid);
	    System.out.println(driver.findElement(By.cssSelector(".im-para.red")).getText());
	    
	    String emailid = driver.findElement(By.cssSelector(".im-para.red")).getText().split("at ")[1].split(" ")[0];
	    
	    driver.switchTo().window(pid);
	    driver.findElement(By.id("username")).sendKeys(emailid);
	    
	    
	

	}

}
