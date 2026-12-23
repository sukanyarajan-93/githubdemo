package introduction;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.Proxy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class httpscertification {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ChromeOptions options = new ChromeOptions();
		
		//1.to accept certs and land on required url
		  options.setAcceptInsecureCerts(true);
		
	   //2. To set proxy to the browser
		Proxy p1 = new Proxy();
		p1.setHttpProxy("ipaddress:4444");
        options.setCapability("proxy",p1);
    
        //3.Popup windows can also be blocked
         options.setExperimentalOption("excludeSwitches",Arrays.asList("disable-popup-blocking"));
         
       //4.set a specific location for downloads while running the test
         Map<String, Object> prefs = new HashMap<String, Object>();
         prefs.put("download.default_directory", "/directory/path");
         options.setExperimentalOption("prefs", prefs);
       
		WebDriver driver = new ChromeDriver(options);
        driver.get("https://expired.badssl.com/");
        System.out.println(driver.getTitle());
         
		
	}

}
