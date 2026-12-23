package introduction;

import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class filterusingjavastreams {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
WebDriver driver = new ChromeDriver();
		
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/offers");
		
		driver.findElement(By.id("search-field")).sendKeys("apple");
		
		List<WebElement> l1 = driver.findElements(By.xpath("//tbody/tr/td[1]"));
		
	List<WebElement> l2=	l1.stream().filter(s->s.getText().contains("pple")).collect(Collectors.toList());
		
	Assert.assertEquals(l2.size(),l1.size());

	}

}
