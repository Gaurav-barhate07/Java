package inharitance;

public class First {

	public static void main(String[] args) {
		Me m=new Me();
		m.Gaurav2();
		
		Name n= new Name();
		n.Barhate();

	}

}
//supper class
class Me{
	
	}
}
// that is the IS-A relation
//sub classs
class Name extends Me{
	public void Barhate() {
		
		// that is the super methos user to the call paretn direct use in chid method
	}
}