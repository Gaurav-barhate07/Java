package classes;

public class First {

	public static void main(String[] args) {
		Tearch t=new Tearch();
		t.name="garuav";
		t.qualification="MSC(CS)";
		t.age=22;
		System.out.println(t.name);
		System.out.println(t.qualification);
		System.out.println(t.age);
		System.out.println("*************************");
		t.name="aniket";
		t.qualification="msc";
		t.age=22;
		System.out.println(t.name);
        System.out.println(t.qualification);
        System.out.println(t.age);
        System.out.println("*************************");
        Tearch two=new Tearch();
        two.name="gauravaaaa";
        System.out.println(two.name);
        
        
	}

}
class Tearch{
	String name;
	String qualification;
	int age;
}