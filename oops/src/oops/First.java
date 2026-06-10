package oops;

public class First {

	public static void main(String[] args) {
		Laptop lap=new Linux();

	}

}

class Laptop{
	public void start() {
		System.out.println("on the laptop");
	}
	public void off() {
		System.out.println("shatdown");
	}
}
class Linux extends Laptop{
	public void start() {
		System.out.println(" laptop is on");
	}
	public void off() {
		System.out.println("power off");
	}
	public void power() {
		System.out.println("power");
	}
}