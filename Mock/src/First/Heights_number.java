package First;

public class Heights_number {

	public static void main(String[] args) {
		int arr[]= {40,20,30,10,40,50,60};
		int first =Integer.MAX_VALUE;
		int second =Integer.MIN_VALUE;
		int third =Integer.MAX_VALUE;
		 for(int num : arr) {
			 if(num<first) {
				 first=second;
				 second=third;
				 third=num;
			 }
			 else if(num<second) {
				 first=second;
				 second=num;
			 }
			 else if(num<third) {
				 third=num;
			 }
		 }
		 
		 System.out.println("first  "+first);
		 System.out.println("second "+second);
		 System.out.println("third  "+third);

	}

}
