package introduction;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

public class findallbrokenlinks {

	public static void main(String[] args) throws MalformedURLException, IOException, URISyntaxException {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		SoftAssert a = new SoftAssert();
		
		List<WebElement> links = driver.findElements(By.cssSelector("li[class='gf-li'] a"));
       
		for(WebElement l1: links)
			
		{
			String url = l1.getAttribute("href");
			HttpURLConnection ctn  = (HttpURLConnection) new URI(url).toURL().openConnection();
			 
			 ctn.setRequestMethod("HEAD");
			 ctn.connect();
			 int stscode = ctn.getResponseCode();	  
		     a.assertTrue(stscode<400, "the link name "+ l1.getText()+" is broken with "+stscode);
			 	   
				  
			 
			 
			
		}
		a.assertAll();
		
		
	}
	

}
