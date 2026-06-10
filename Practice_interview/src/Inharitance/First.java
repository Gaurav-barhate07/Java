package Inharitance;

public class First {

	public static void main(String[] args) {
	      Animal ani = new Dog();
	      ani.sound();

	}

}

class Animal{
	void sound(){
		this.cat();
		System.out.println("animal make sound");
	}
	void cat() {
		System.out.println("cat is mowwww");
	}
}
class Dog extends Animal{
	void sound() {
		super.sound();
		System.out.println("Dog");
	}
}