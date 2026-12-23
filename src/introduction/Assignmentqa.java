package introduction;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Assignmentqa {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		//driver.findElement(By.xpath("//input[@value='option2']")).click();
		//String labelname = 
				Thread.sleep(5000);
				
		System.out.println(driver.findElement(By.xpath("//input[@value='option2']")).getText());
				
		System.out.println("xxx{'");
		//System.out.println(labelname);
		
	/*	WebElement sd = driver.findElement(By.id("dropdown-class-example"));
		Select dropdown = new Select(sd);
		dropdown.selectByVisibleText(labelname);
		
		driver.findElement(By.id("name")).sendKeys(labelname);
		
		driver.findElement(By.id("alertbtn")).click();
		System.out.println(driver.switchTo().alert().getText());
		*/
	}

}
