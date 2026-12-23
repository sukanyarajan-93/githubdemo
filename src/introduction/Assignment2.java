package introduction;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Assignment2 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://rahulshettyacademy.com/angularpractice/");
		Thread.sleep(2000);
		driver.findElement(By.name("name")).sendKeys("SukanyaRajan");
		driver.findElement(By.name("email")).sendKeys("sukanya.virgo@gmail.com");
		driver.findElement(By.id("exampleInputPassword1")).sendKeys("susu21513");
		driver.findElement(By.id("exampleCheck1")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//div/select[@id='exampleFormControlSelect1']/option[2]")).click();
		//System.out.println(driver.findElement(By.id("exampleFormControlSelect1")).getText());
		driver.findElement(By.id("inlineRadio1")).click();
		driver.findElement(By.name("bday")).sendKeys("03/03/1993");
		driver.findElement(By.xpath("//input[@value='Submit']")).click();
		Thread.sleep(2000);
		System.out.println(driver.findElement(By.cssSelector(".alert.alert-success.alert-dismissible")).getText());
		
		
		

	}
}
