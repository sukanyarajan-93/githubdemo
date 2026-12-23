package introduction;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class brokenlink {

	public static void main(String[] args) throws MalformedURLException, IOException, URISyntaxException {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		
		//step1: get the url using SE
		String url = driver.findElement(By.cssSelector("a[href*='brokenlink']")).getAttribute("href");
		
		//step2. create object for URI class and call openconnection method
		HttpURLConnection ctn  = (HttpURLConnection) new URI(url).toURL().openConnection();
		
		//use the object ctn to create reqmethod,connection and get response code
		 ctn.setRequestMethod("HEAD");
		 ctn.connect();
		 int stscode = ctn.getResponseCode();
	     System.out.println(stscode);	
		

	}

}
