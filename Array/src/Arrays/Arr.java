package Arrays;

public class Arr {
	
	public static void main(String[]args) {
		
		
	
			int[][] arr = new int[2][];
			arr[0]=new int[1];
			arr[1]=new int[2];
			
			arr[0][0]=21;
			
			
			arr[1][0]=10;
			arr[1][1]=20;
			  for(int i=0;i<2;i++) {
				  for(int j=0;j<arr[i].length;j++) {
					  System.out.print(arr[i][j]+" ");
				  }
				  System.out.println();
			  }
			

		}
	
}
