package oeride;

public class First {

	public static void main(String[] args) {
          Running run=new Running();
          run.Run();
          run.Ru();
	}
}
//thas is the overloading
class Car{
	    public static void Ru() {
		System.out.println("running the car first");
	 }
}
class Running extends Car{
	public static void Run() {
		System.out.println("running the car second");
	}
}