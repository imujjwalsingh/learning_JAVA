package classRoomTry;

import java.util.Arrays;

public class Test5 {

	public static void main(String[] args) {
			
		int [][] a = {{1,3,5},{9,2,1}};
		int [][] b = {{2,1,2},{3,5,1}};
		
		int [][] c = new int[2][3];
		
		for(int i = 0; i<a.length; i++) {
			for(int j = 0; j<a[i].length; j++) {
				c[i][j] = a[i][j] + b[i][j];
				System.out.print(c[i][j]  +  "\t");
			}
			System.out.println();
		}
		
		for(int[] n: a) {
			System.out.println(Arrays.toString(n));
		}
	}

}
