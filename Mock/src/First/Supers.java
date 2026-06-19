package First;

public class Supers {

	public static void main(String[] args) {
		AA a = new CC();
		a.AA();
		a.My();
	

	}

}

class AA{
	public void AA() {
		System.out.println("my name is A");
	}
	public void My() {
		
	}
}

class BB{
public void BB() {
	System.out.println("this name is BB");
}
}


class CC extends AA{
	public void AA() {
		super.AA();
		System.out.println("A is not my name");
	
		System.out.println("my name is gaurav");
	}
	public void My() {
		this.AA();
		System.out.println("MY full name is gaurav uttam barhate");
	}
}












