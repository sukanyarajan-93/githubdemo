package testcases;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class carloan {
	
	@BeforeMethod
	public void bfm()
	{
		
		System.out.println("hi its me");
		
		
	}
	
	@AfterMethod
	public void afm()
	{
		
		System.out.println("bye ");
		
		
	}
	
	@Test(groups= {"fishy"})
	public void webcarlogin() {
		
		System.out.println("car loan login through web");
		
	}
	
	@Test
	public void mobilelogincar() {
		
		System.out.println("car loan login through app");
		
	}
	
	@Test
	public void apilogincar() {
		
		System.out.println("car loan login through API");
		
	}	
	
	
	

}
