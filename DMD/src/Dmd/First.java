package Dmd;

public class First {

	public static void main(String[] args) {
		Payment pay = new UPI();
        Payment pay2 = new CreditCard();
        pay.Pay(30700.50);
        pay2.Pay(20000);
	}
}
interface Payment{
	abstract void Pay(double Amount);
	 default public void My(double Amount) {
		System.out.println("Your Payment " +Amount);
	}
}
class UPI implements Payment{
	 public void Pay(double Amount) {
		 if(Amount<=30000) {
		System.out.println("Paid using the UPI : " + Amount);
		 }
		 else {
			 if(Amount>0) {
				 System.out.println("your UPI has a problem plse use the CreditCard ");
				 System.out.println("your UPI limit is only 30000 $ do not withrow the extra Amount");
			 }
		 }
	}
}
class CreditCard implements Payment{
	public void Pay(double Amount) {
		if(Amount>0) {
		System.out.println("Paid using the CreditCard : " + Amount);
		}
		else {
			System.out.println("your Acount has no Balance "+ Amount);
		}
	}
	
}
