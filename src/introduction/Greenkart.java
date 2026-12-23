package introduction;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;


public class Greenkart {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		WebDriverWait x = new WebDriverWait(driver,Duration.ofSeconds(5));
		
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");
		
		String[] vegetables = {"Cucumber","Brocolli","Cauliflower"};
		shopitems(driver,vegetables);
		
		driver.findElement(By.xpath("//img[@alt='Cart']")).click();
		driver.findElement(By.xpath("//button[text()='PROCEED TO CHECKOUT']")).click();
		driver.findElement(By.xpath("//input[@class='promoCode']")).sendKeys("rahulshettyacademy");
		driver.findElement(By.xpath("//button[@class='promoBtn']")).click();
		
		x.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[@class='promoBtn']")));
		System.out.println(driver.findElement(By.className("promoInfo")).getText());
		
		driver.findElement(By.xpath("//*[text()='Place Order']")).click();
		
		x.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div/select")));
		
		WebElement sd = driver.findElement(By.xpath("//div/select"));
		
		Select dropdown = new Select(sd);
		dropdown.selectByValue("India");
		
		driver.findElement(By.xpath("//input[@type='checkbox']")).click();
		driver.findElement(By.xpath("//button[text()='Proceed']")).click();
		
       // Thread.sleep(3000);
        
		
		
		
		
		
	}
	
	public static void shopitems(WebDriver driver,String[] vegetables)
	{
		
		int loop=0;
		List<WebElement> products = driver.findElements(By.xpath("//h4[@class='product-name']"));

		List vegetableslist = Arrays.asList(vegetables);

		for (int i = 0; i <= products.size(); i++) {
			// System.out.println(i);
			// System.out.println(products.get(i).getText());

			String[] name = products.get(i).getText().split(" ");

			if (vegetableslist.contains(name[0])) {
				loop++;
				System.out.println(name[0]);
				driver.findElements(By.xpath("//div[@class='product-action']/button")).get(i).click();
				if (loop == vegetableslist.size()) {
					break;
				}
			}

	   }
		
		
		
		
		
}
		
	
}