package introduction;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class selprog1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	
		
		//Firefox browser
		//System.setProperty("webdriver.gecko.driver","C:\\Users\\fries\\OneDrive\\Documents\\geckodriver-v0.36.0-win64");
		//WebDriver driver = new FirefoxDriver();
		
		//Chrome browser
		//System.setProperty("webdriver.chrome.driver","C:\Users\fries\OneDrive\Documents\chromedriver.exe");
	   //WebDriver driver = new ChromeDriver();
		
		//Microsoft Edge
		System.setProperty("webdriver.edge.driver","C:\\Users\\fries\\OneDrive\\Documents\\msedgedriver.exe");
		   WebDriver driver = new EdgeDriver();
			driver.get("https://www.gemsoo-alquoz.com/");
			
			System.out.println(driver.getTitle());
			System.out.println(driver.getCurrentUrl());
			
		
			
			//driver.quit();
	        
		    	
	}

}
