package testcases;


import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class OOPSCONCEPTS {
	@BeforeMethod
	public  void def()
	{
		System.out.println("i come before every method");
			
	}
	
	@AfterMethod
	public void ghi()
	{
		System.out.println("i come after every method");
	}
	
	public void abc() {
		
		System.out.println(" i am from parent");
	}

	
	
}
