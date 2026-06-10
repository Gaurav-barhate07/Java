package Static;

public class First {

	public static void main(String[] args) {
		Demo d = new Demo();
		d.Demo();
		System.out.println(Demo.Name);
	}

}

class Demo{
	static public void Demo() {
		System.out.println("Hello");
	}
	static {
		Name="gaurav";
		Demo.Demo();
	}
	static {
//		Demo.Demo();
		System.out.println("static");
		Name ="Gaurav";
		
	}
	static String Name ;
	
}