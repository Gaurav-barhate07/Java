package inharitance;

public class Demo {

	public static void main(String[] args) {
		Actor act=new Actor();
	}

}

class Acting{
	public void Gaurav(int i,int j) {
	int addition= i+j;
	System.out.println(addition);
	}
	public Acting(int i) {
		
		System.out.println("parent constructor : "+i);
	}
	public Acting() {
	    this.Gaurav(10,10);
		System.out.println("may");
	}
}

class Actor extends Acting{

	public Actor() {
		super();
	}
}