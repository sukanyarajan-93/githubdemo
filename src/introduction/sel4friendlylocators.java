package introduction;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import  static org.openqa.selenium.support.locators.RelativeLocator.*;
public class sel4friendlylocators {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/angularpractice/");
	    WebElement nameeditbox =	driver.findElement(By.cssSelector("input[name='name']"));
		System.out.println(driver.findElement(with (By.tagName("label")).above(nameeditbox)).getText());
		
		WebElement chk = driver.findElement(By.cssSelector("label[class='form-check-label']"));
		driver.findElement(with(By.tagName("input")).toLeftOf(chk)).click();
		
		
		WebElement dob = driver.findElement(By.cssSelector("label[for='dateofBirth']"));
		driver.findElement(with(By.tagName("input")).below(dob)).click();
		
		
		
		

	}

}
