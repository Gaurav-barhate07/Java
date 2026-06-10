package Dmd;

public class Second {

	public static void main(String[] args) {
		 Cat c = new Animals();
		 c.Cat();
		 
		 Dog d = new Animals();
		 d.Dog();

	}

}


interface Cat{
	default public void Cat() {
		System.out.println("hello Cat");
	}
}

interface Dog{
	default public void Dog() {
		System.out.println("hello dog ");
	}
}


class Animals implements Cat,Dog{
	public void Cat() {
		System.out.println("mowww");
	}
	public void Dog() {
		System.out.println("bhowww");
	}
}