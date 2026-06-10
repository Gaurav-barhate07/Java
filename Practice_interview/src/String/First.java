package String;

import java.util.Scanner;

public class First {

	public static void main(String[] args) {
	       Scanner scan =new Scanner(System.in);
	       int rows = 0;
	       rows=scan.nextInt();
	       int[][] arr = new int[rows][];
	       System.out.println("Take The Rows "+ arr.length);
	       for(int i=0;i<arr.length;i++) {
	    	   System.out.println("Rows Number " +i);
	    	   arr[i]=new int[scan.nextInt()];
	       }
	       
	    
	}

}
