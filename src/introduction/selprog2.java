package introduction;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;

public class selprog2 {

	public static void main(String[] args) throws InterruptedException{
		// TODO Auto-generated method stub
		 //System.setProperty("webdriver.chrome.driver","C:\\Users\\fries\\OneDrive\\Documents\\chromedriver.exe");
		   String name= "sukanya"; 
		   WebDriver driver = new EdgeDriver();
		   driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		   String pwd = passwordcapture(driver);
		   driver.get("https://rahulshettyacademy.com/locatorspractice/");
		      driver.findElement(By.id("inputUsername")).sendKeys(name);
		     
			  driver.findElement(By.cssSelector("input[type*='pass']")).sendKeys(pwd);
			  driver.findElement(By.name("chkboxOne")).click();
			  driver.findElement(By.name("chkboxTwo")).click();
			  driver.findElement(By.xpath("//button[contains(@class,'submit')]")).click(); 
			  Thread.sleep(2000);
			  System.out.println(driver.findElement(By.tagName("p")).getText());
			  Assert.assertEquals(driver.findElement(By.tagName("p")).getText(),"You are successfully logged in.");
			  Assert.assertEquals(driver.findElement(By.tagName("h2")).getText(),"Hello "+name+","); 
			  
			  driver.findElement(By.xpath("//*[text()='Log Out']")).click();
			  
			   driver.close();
			  
		  
}

public static String passwordcapture(WebDriver driver ) throws InterruptedException{
	
	 driver.get("https://rahulshettyacademy.com/locatorspractice/");
	 driver.findElement(By.linkText("Forgot your password?")).click();
	 Thread.sleep(1000);
	 driver.findElement(By.cssSelector("button[class='reset-pwd-btn']")).click();
	 
	 String password = driver.findElement(By.cssSelector("p[class='infoMsg']")).getText();
	 String[] Passarray = password.split("'");
	 return Passarray[1];
	 
}

}
	 
	
