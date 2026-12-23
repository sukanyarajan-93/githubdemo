package introduction;

import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class sortwebtable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       WebDriver driver = new ChromeDriver();
       
       driver.get("https://rahulshettyacademy.com/seleniumPractise/#/offers");
      // driver.findElement(By.linkText("Top Deals")).click();
       driver.findElement(By.xpath("//thead/tr/th[1]")).click();
      List<WebElement> sl= driver.findElements(By.xpath("//tbody/tr/td[1]"));
    List<String> sl1 =   sl.stream().map(s->s.getText()).collect(Collectors.toList());
  List<String> newsortedlist =   sl1.stream().sorted().collect(Collectors.toList());
  
  Assert.assertTrue(sl1.equals(newsortedlist));
  
      
       
       
       
	}

}
