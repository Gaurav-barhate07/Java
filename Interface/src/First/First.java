package First;

public class First {

	public static void main(String[] args) {
	  Demo3 demo = new Demo3();
	  demo.Demo();
  
	}

}

interface Demo{
     void Demo();
}
interface Demo2{
    void Demo();
}
class Demo3 implements Demo2,Demo{

	@Override
	public void Demo() {
		// TODO Auto-generated method stub
		                       
		
	}
	
}