package First;

public class First {

	public static void main(String[] args) {
		Demo d = new Demo() {

			
			public void Stop() {
				System.out.println("hello inner class");
				
			};
			
		};
		d.Run();
		d.Stop();

	}

}

abstract class Demo{
	public void Run() {
		System.out.println("hello run");
	}
	public abstract void Stop();
}