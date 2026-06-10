package Encapsulation;

public class First {

	public static void main(String[] args) {
		Student stu = new Student();
	      stu.name="gaurav";
	  
	      //    System.out.println(stu.name); this is directly access in constructre becous that is use a public keyword
// *******************************************************************************************************************************
//	    and this method use to the private key word why becouse the security and data  hiding to not directly access the value 
/// that use the seter and geter for security
	      //		stu.setStudent("gaurav");
//		System.out.println(stu.getStudent());

	}

}

class Student{
	public String name;
	
	public void setStudent(String myname) {
		this.name=myname;
	}
	public String getStudent() {	
		return name;
	}
}
