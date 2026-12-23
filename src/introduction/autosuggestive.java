package introduction;

import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
public class autosuggestive {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
	    driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
	    driver.findElement(By.id("autosuggest")).sendKeys("bul");
	    //Thread.sleep();
	   List<WebElement> cnames = driver.findElements(By.cssSelector("li[class='ui-menu-item'] a"));
	    
	    for(WebElement c1 : cnames)
	    { 
	    	 if(c1.getText().equalsIgnoreCase("bulgaria"))
	    	 {      
	    		    c1.click();
	    	    	break;
	    	 }
	    }
		

	}

}
