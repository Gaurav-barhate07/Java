package Handaling;

public class First {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Animal ani = new Animal("Dog");
		System.out.println(ani.massege);
		
		Taiger ta = new Taiger("hello  taiger");
		System.out.println(ta.massege);

	}

}
class Animal{
	String massege;
	public Animal(String msg) {
		this.massege=msg;
	}
	public String getAnimal() {
		return this.massege;
	}
}


class Taiger extends Animal{
	public Taiger(String msg) {
		super(msg);
		
	}

	
}