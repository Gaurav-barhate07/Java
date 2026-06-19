package First;

public class DMD {

	public static void main(String[] args) {
		Final f = new Final();
		
		f.Sol();
		f.End();
	}

}

interface A{
	default void Sol() {
		System.out.println("hello");
	}
}
interface B{
	default void End() {
		System.out.println("end");
	}
}
class Final implements A , B{
	public void Sol() {
	
		System.out.println("sol is sol");
	}
	public void End() {
		System.out.println("end is sol value");
	}
	
}