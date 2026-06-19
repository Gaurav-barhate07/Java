package First;

public class Scp {

	public static void main(String[] args) {
//      int prime = 50;
//      for(int i=1;i<=prime;i++) {
//    	      int count=0;
//    	      for(int j=1;j<=i;j++) {
//    	    	    if(i%j==0) {
//    	    	    	count++;
//    	    	    }
//    	      }
//    	      if(count==2) {
//    	    	  System.out.println(i);
//    	      }
//      }
		
//		int a =0;
//		int b=1;
//		for(int i=1;i<10;i++) {
//			System.out.println(a+" ");
//			int c=a+b;
//			a=b;
//			b=c;
//		}
//		
//		int arr[]= {10,20,60,50,40,30};
//		int first=Integer.MIN_VALUE;
//		int second= Integer.MIN_VALUE;
//		int third = Integer.MIN_VALUE;
//		
//		
//		for(int num : arr) {
//			if(num>first) {
//				third=second;
//				second=first;
//				first=num;
//			}
//			else if(num>second) {
//				third=second;
//				second=num;
//			}
//			else if(num>third) {
//				third=num;
//			}
//		}
//		System.out.println("Heigh"+first);
//		System.out.println("Second Height"+second);
//		System.out.println("Third Height"+third);

		
		
		
		int min= Integer.MIN_VALUE;
		int sec= Integer.MIN_VALUE;
		int max = Integer.MAX_VALUE;
		int arr[]= {1,2,3,4,5,6,7,8,9};
		  for(int i=1;i<arr.length;i++) {
			  if(min<arr[i]) {
				  sec=min;
				  min=arr[i];
			  }
			  else if(max>arr[i]) {
				  max=arr[i];
			  }
		  }
		  
		  System.out.println("Min:  "+min);
			System.out.println("Max:  "+max);
			System.out.println("SEC: "+sec);
	}
	

}
