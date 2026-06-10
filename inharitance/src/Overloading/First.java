package Overloading;

public class First {

	public static void main(String[] args) {
		Loading load = new Loading();
//		load.Gaurav(1);

		load.Gaurav();
		load.My();
		Over.Gaurav();
		Over.My();
	}

}
//that is overloading
class Over{
	public static void Gaurav() {
		System.out.println("gaurav");
	}
	public static void My() {
		System.out.println("ssss");
	}
	
}
class Loading extends Over{
	public static void Gaurav() {
		System.out.println("Barhate");
	}
	public static void My() {
		System.out.println("aaa");
	}
}