package testcases;

import org.testng.Assert;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class homeloan {
	
	@BeforeTest
	public void first()
	{     
		System.out.println("im the first one before test");    
	
	}
	
	@BeforeSuite
	public void bfs()
	{  System.out.println("iam before suite");
	}
	
	
	@AfterSuite
	public void afs()
	{
		System.out.println("iam after suite");
		
	}
	@AfterTest
	public void last()
	{  
		System.out.println("im the last one after test");
		
	}
	@Test(groups= {"fishy"})
	public void homeloanweblogin() {
		
		System.out.println("home loan login through web");
		
	}
	
	@Parameters({"lname"})
	@Test
	public void homeloanmobilelogin(String a) {
		
		System.out.println("home loan login through app "+ a);
		
	}
	
	@Test
	public void homelaonapilogincar() {
		
		System.out.println("home loan login through API");
		Assert.assertTrue(false);
	}	

}
