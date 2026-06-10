package oeride;

public class Second {

	public static void main(String[] args) {
		
      Raise r=new Raise();
      r.speed();
	}

}
class Baike{
	 public static void speed() {
		System.out.println("per houre 40km");
	}
	
}

class Raise extends Baike{
	public static void speed() {
		System.out.println("per houre 60km");
	}
}