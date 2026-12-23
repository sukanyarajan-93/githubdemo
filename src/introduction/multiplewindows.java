package introduction;

import java.io.File;
import java.io.IOException;
import java.util.Iterator;

import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class multiplewindows {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/angularpractice/");
		driver.switchTo().newWindow(WindowType.WINDOW);
		/*code to get  the id of new tab*/
		Set<String> wid = driver.getWindowHandles();
		Iterator <String> it = wid.iterator();
		String pid= it.next();
	    String cid = it.next();
		driver.switchTo().window(cid);
		
		//pass the url to this new tab
		driver.get("https://courses.rahulshettyacademy.com/l/products?sortKey=recommended&sortDirection=asc&page=1");
		String coursename= driver.findElements(By.xpath("//div/a/div/div/h2")).get(1).getText();
		System.out.println(coursename);
		driver.switchTo().window(pid);
		WebElement name = driver.findElement(By.name("name"));
		name.sendKeys(coursename);
		
		//take the screenshot 0f thus elemnet
		File f= name.getScreenshotAs(OutputType.FILE);
	    FileUtils.copyFile(f, new File("screensh.png"));
		
	    //find the height and width of this web ele
	    
	    System.out.println(name.getRect().getHeight());
	    
	    System.out.println(name.getRect().getWidth());
		//driver.quit();
		
		
		
	}

}
