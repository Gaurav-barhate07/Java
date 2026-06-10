package Encapsulation;

public class Third {

	public static void main(String[] args) {
		Name n = new Name();
		
		System.out.println(n.getName("gaurav",22));

	}

}

class Name{
	private String Name;
	private int Age;
	public Name getName(String Name,int Age) {
		return this;
	}
}