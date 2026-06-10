package polymorphism;

public class First {

	public static void main(String[] args) {
		Dog d=new Cat();
		d.Dog();
		d.Dog();
		
		Cat c=new Cat();
		c.Dog(10);

	}

}

class Dog{
	public void Dog() {
		for(int i=0;i<10;i++) {
			System.out.println("0 to 9 :  "+i);
		}
	}
}
class Cat extends Dog{
	public void Dog() {
		for(int i=0;i<10;i++) {
			System.out.println("that is the number 0 to " +i+"  :  "+i);
		}
	}
	public void Dog(int i) {
		System.out.println(i);
	}
}