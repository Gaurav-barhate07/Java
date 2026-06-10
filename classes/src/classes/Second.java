package classes;

public class Second {

	public static void main(String[] args) {
	    
		Car c=new Car("BMW","0001",680002);
		System.out.println(c.name);
	   System.out.println(c.model_numbr);
	   System.out.println(c.price);
		

	}

}
class Car{
	String name;
	String model_numbr;
	int price;
	public Car(String na,String mn,int pri) {
		this.name=na;
		this.model_numbr=mn;
		this.price=pri;
	}
}