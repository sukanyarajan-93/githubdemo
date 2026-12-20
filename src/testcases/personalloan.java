package testcases;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;



public class personalloan {
	
	@BeforeClass
	
	public void bfc()
	{
		System.out.println("im first onev in the personal loan class");
		
	}
	
	@DataProvider
	public Object[][] getdata()
	{
		Object[][] data = new Object[3][2];
		data[0][0] = "usset1";
		data[0][1] = "pwdset1";
		data[1][0] = "usset2";
		data[1][1]= "pwdset2";
		data[2][0] = "uset3";
		data[2][1] = "pwdset3";
		
		return data;
	}
	
	
	
	@Parameters({"lname"})
    @Test
	public void aeblogin(String linkname) {
		
		System.out.println("personal loan login through "+ linkname);
		
	}
	
	@Test(dependsOnMethods= {"aeblogin"})
	public void amobilelogin() {
		
		System.out.println("personal loan login through mobile");
		
	}
	
	@Test(enabled = true)
	public void beblogin() {
		
		System.out.println("personal loan login through web2");
		
	}
	
	
	@Test(dataProvider = "getdata")
	public void afc(String us, String pwd)
	{
		System.out.println("im last onev in tis class "+ us + " " + pwd);
		
	}
	
	@Test(groups= {"fishy"})
	public void apilogin() {
		
		System.out.println("personal loan login through API");
		
	}
	

}
