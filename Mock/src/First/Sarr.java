package First;

import java.util.Scanner;

public class Sarr {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int rows = 0;
		System.out.println("Enter the Rows");
		rows=scan.nextInt();
		int[][] arr = new int[rows][];
		System.out.println("Taken the rows"+arr.length);
  for(int i=0;i<arr.length;i++) {
	  arr[i]=new int[scan.nextInt()];
  }
         
  
  System.out.println("colm");
  for(int i=0;i<arr.length;i++) {
	  System.out.println("rows are the "+i+"and colms"+arr.length+"columns");
	  for(int j=0;j<arr[i].length;j++) {
		  arr[i][j]=scan.nextInt();
	  }
  }
  
  for(int i=0;i<arr.length;i++) {
	  for(int j=0;j<arr[i].length;j++) {
		  System.out.print(arr[i][j]+" ");
	  }
	  System.out.println();
	  
  }
  
  
	}

}
