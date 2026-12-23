package introduction;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class a22 {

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
		WebElement dropdown = driver.findElement(By.id("exampleFormControlSelect1"));
		Select gender = new Select(dropdown);
		gender.selectByVisibleText("Female");
		System.out.println(gender.getFirstSelectedOption().getText());
		

	}

}
