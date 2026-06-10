package First;

public class Second {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Animal ani = new King();
		ani.Cat();
		ani.Dog();

	}

}
abstract class Animal{
	abstract public void Dog();
	public void Cat() {
		System.out.println("moow");
	}
	
}
class King extends Animal{
	public void Dog() {
		System.out.println("Dog");
	}
	public void Mow() {
		System.out.println("Cat");
	}
}