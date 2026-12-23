package introduction;

import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
public class browsernavigations {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
    WebDriver driver = new ChromeDriver();
    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    driver.manage().window().maximize();
    driver.get("http:google.com");
    driver.navigate().to("https://www.gemsoo-alquoz.com/");
    //Thread.sleep(1000);
    driver.navigate().back();
    driver.navigate().forward();
    
    
	}

}
