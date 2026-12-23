package introduction;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class prog2 {

	public static void main(String[] args){
		// TODO Auto-generated method stub
		   System.setProperty("webdriver.chrome.driver","C:\\Users\\fries\\OneDrive\\Documents\\chromedriver.exe");
		   WebDriver driver = new ChromeDriver();
		   driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		   driver.get("https://rahulshettyacademy.com/locatorspractice/");
		 //  driver.findElement(By.name("items-center")).click();
		   driver.findElement(By.id("inputUsername")).sendKeys("rahul");
		   driver.findElement(By.name("inputPassword")).sendKeys( "abcd123");
		   driver.findElement(By.className("signInBtn")).click(); 
		   System.out.println(driver.findElement(By.cssSelector("p[class='error']")).getText());
		   //driver.findElement(By.id("email")).sendKeys("sukanya.virgo@gmail.com");
		   //driver.findElement(By.id("otp-login-btn")).click();
		   driver.findElement(By.linkText("Forgot your password?")).click();
		   driver.findElement(By.xpath("//input[@type='text'][1]")).sendKeys("sukanya");
		   driver.findElement(By.xpath("//input[@type='text'][2]")).sendKeys("sukanya.virgo@google.com");
		   driver.findElement(By.xpath("//input[@type='text'][2]")).clear();
		   driver.findElement(By.xpath("//input[@placeholder='Email']")).sendKeys("sukanya.virgo@gmail.com");
		  driver.findElement(By.xpath("//form/input[3]")).sendKeys("8807204735");
		  driver.findElement(By.xpath("//div/button[2]")).click();
		  System.out.println(driver.findElement(By.className("infoMsg")).getText());
		
		  driver.findElement(By.xpath("//button[contains(@class,'go-to')]")).click();
		  driver.findElement(By.xpath("//form/input[1]")).sendKeys("rahul");
		  driver.findElement(By.cssSelector("input[type*='pass']")).sendKeys("rahulshettyacademy");
		  driver.findElement(By.name("chkboxOne")).click();
		  driver.findElement(By.name("chkboxTwo")).click();
		  driver.findElement(By.xpath("//button[contains(@class,'submit')]")).click();  
		  
	}}