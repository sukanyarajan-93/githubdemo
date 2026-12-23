package introduction;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class frames {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		
driver.get("http://jqueryui.com/droppable/");
System.out.println(driver.findElements(By.tagName("iframe")).size());

driver.switchTo().frame(0);
Actions a = new Actions(driver);
WebElement sr = driver.findElement(By.id("draggable"));
WebElement tr = driver.findElement(By.id("droppable"));
a.dragAndDrop(sr, tr).build().perform();
driver.switchTo().defaultContent();
driver.findElement(By.linkText("Spinner")).click();








	}

}
