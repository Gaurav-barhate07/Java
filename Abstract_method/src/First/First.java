package First;

public class First {

	public static void main(String[] args) {
	 Teacher teach = new Gaurav();
	 teach.Study();
	  
      
	}

}

abstract class Teacher{
	abstract public void Study();
}
class Gaurav extends Teacher{
	public void Study() {
		System.out.println("i am studying");
	}
}