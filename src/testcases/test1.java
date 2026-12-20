package testcases;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class test1 {
	
	
	@Parameters({"lname"})
	@Test
	
	public void t1(String b)
	{ System.out.println(" hi hello" + b);
	
	}
	
	@Test
	public void t2()
	{  System.out.println(" hi hello dear");
	
	}
	

}
