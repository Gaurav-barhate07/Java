package Encapsulation;

public class Second {

	public static void main(String[] args) {
		Coustmor c= new Coustmor();
		c.setCoustmor("Gaurav Barhate\n","360136689742\n","gauravbarhate71@gmail.com");
		System.out.println(c.getCoustmor());

	}

}
class Coustmor{

	private String name;
	private String AddaherNumber;
	private String EmailId;
	public void setCoustmor(String YourName,String YourAddharNumber , String YourEmailId){
		this.name=YourName;
		this.AddaherNumber=YourAddharNumber;
		this.EmailId=YourEmailId;
	}
	public String getCoustmor() {
		
		return "Your Name : "+name+"Your Addhar Number : "+AddaherNumber+"Your Email Id : "+EmailId;

	}
}