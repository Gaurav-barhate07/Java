package First;

public class Ab {

	public static void main(String[] args) {
         Cat ani = new Dog();
          ani.Cat();
          ani.Cats();
        
         Animal an  = new   Dog();
         an.Day();
         an.Demo();
	}

}

interface Animal{
	
	abstract void Demo();
	
	default void Day() {
		
	   System.out.println("my day Animal day");
	}
}

interface Cat{
	abstract void Cat();
	default void Cats() {
		
		System.out.println("this cat is so cute");
	}
}
class Dog implements Cat, Animal{

	public void Cat() {
		System.out.println("Cat is very Hungry : implement the cat in dog");
		
	}
	public void Cats() {
		System.out.println("soo cute : vorried the Cats");
	}
	@Override
	public void Demo() {
		System.out.println("my name is the jurman Shefurd");
		
	}
	public void Day() {
		Animal.super.Day();
	}
	

}