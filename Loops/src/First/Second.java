package First;

public class Second {

	public static void main(String[] args) {
		int[][] arr= new int[2][3];
		arr[0][0]=12;
		arr[0][1]=21;
		
		arr[1][0]=32;
		arr[1][1]=53;
		arr[1][2]=21;
		
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr[i].length;j++) {
				System.out.print(arr[i][j]+" ");
			}
			System.out.println();
		}

	}

}
