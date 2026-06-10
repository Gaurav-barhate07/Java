package Encapsulation;

public class First {

	public static void main(String[] args) {
		 Animal ani = new Animal();
		 ani.name="gaurav";
		 System.out.println(ani.name);

	}

}

class Animal{
	String name;
	String number;
	public void setName(String name) {
		this.name=name;
	}
	public String getName() {
		return name;
	}
}