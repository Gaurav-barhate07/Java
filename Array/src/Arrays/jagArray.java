package Arrays;

import java.util.Scanner;

public class jagArray {
  public static void main(String[] args) {
	  Scanner scan=new Scanner(System.in);
	  int rows=scan.nextInt();
	  int[][] arr=new int[rows][];
	  int add=scan.nextInt();
	  for(int i=0;i<arr.length;i++) {
		  for(int j=0;j<arr.length;j++) {
			  arr[i][j]=scan.nextInt();
		  }
	  }
	  for(int i=0;i<arr.length;i++) {
		  for(int j=0;j<arr[i].length;j++) {
			  System.out.print(arr[i][j]);
		  }
		  System.out.println();
	  }
  }
}
