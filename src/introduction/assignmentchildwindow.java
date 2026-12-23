package introduction;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class assignmentchildwindow {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/");
		
		driver.findElement(By.xpath("//ul/li/a[text()='Multiple Windows']")).click();
		driver.findElement(By.xpath("//div/a[text()='Click Here']")).click();
		Set<String>  wid = driver.getWindowHandles();
		Iterator<String> it = wid.iterator();
	    String pid= it.next();
	    String cid = it.next();
	    driver.switchTo().window(cid);
	    System.out.println(driver.findElement(By.xpath("//div/h3[text()='New Window']")).getText());
	    
	    driver.switchTo().window(pid);
	    
	    System.out.println(driver.findElement(By.xpath("//div/h3[text()='Opening a new window']")).getText());
	    

	}

}
