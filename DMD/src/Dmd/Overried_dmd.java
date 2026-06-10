package Dmd;

public class Overried_dmd {

	public static void main(String[] args) {
		
		Me u = new Uss();
	    
	    You y = new Uss();
	    y.Your();
	}

}

interface Me{
	
	default public void Class() {
		System.out.println("gaurav");
	}
}
interface You {
	default public void Your() {
		System.out.println("hello what's your good name");
	}
}
class Uss implements Me,You{
	public void Your() {
		System.out.println("your name");
	}
	 public void Class() {	
		System.out.println("overried");
	}
	 
}