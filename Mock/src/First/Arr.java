package First;

import java.util.Scanner;

public class Arr {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		System.out.println("enter the rows");
		int rows = 0;
		rows=scan.nextInt();
	
		int[][] arr=new int[rows][];
		System.out.println("rows take "+ arr.length);
		for(int i=0;i<arr.length;i++) {
			arr[i]=new int[scan.nextInt()];
		}
		
	
		
		for(int i=0;i<arr.length;i++) {
			System.out.println("rowws "+arr[i].length+" has colm "+i);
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
