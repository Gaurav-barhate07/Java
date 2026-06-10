package InterFace;

public class First {

	public static void main(String[] args) {
		Gaurav g = new Barhate();
		g.Car();
		g.Name();

	}

}
interface Gaurav{
	public abstract void Car();
	void Name();
}
class Barhate implements Gaurav{
	public void Car() {
		
		          System.out.println("Gaurav Barhate");                       
	}

	@Override
	public void Name() {
	
		System.out.println("my name is gaurav barhate");
		
	}
}