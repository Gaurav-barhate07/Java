package inharitance;

public class New {

	public static void main(String[] args) {
		Third_3 three = new Third_3();

	}

}

class First_1{
	public First_1() {
		System.out.println("first...");
	}
}
class Second_2 extends First_1 {
	public Second_2() {
		System.out.println("Second...");
	}
}
class Third_3 extends Second_2{
	public Third_3() {
		System.out.println("Third...");
	}
}

