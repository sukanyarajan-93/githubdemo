package testcases;

public class parameterizedconstructor {
	
	
	int a= 1;
	public parameterizedconstructor() {
		
	}
	
	public parameterizedconstructor(int a) {
		
		this.a = a;
		
	}

	public int inc(){
		
		a=a+1;
		return a;
		
	}
	
	public int dec(){
		
		a=a-1;
		return a;
	}
	
}
