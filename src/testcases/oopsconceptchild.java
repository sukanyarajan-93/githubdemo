package testcases;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class oopsconceptchild extends OOPSCONCEPTS{
	
	parameterizedconstructor obj = new parameterizedconstructor();
	parameterizedconstructor obj1 = new parameterizedconstructor(3);
	
	
@Test	
public void child() {
	
		System.out.println( obj.inc());
		System.out.println( obj1.inc());
		System.out.println( obj1.dec());
		System.out.println(	obj.dec());
		
		abc();
}	
		
	

}
