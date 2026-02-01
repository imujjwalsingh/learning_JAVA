package array2d;

import java.util.Arrays;

public class Test2 {

	public static void main(String[] args) {
		
		int [][] a = {{1,2,1}, {3,5,4}, {3,2,1}};
		int [][] b = {{1,2,4},{4,2,1},{1,1,1}};
		
		int [][] c = new int [3][3];
		for(int i = 0; i<a.length; i++) {
			for(int j = 0; j<a.length; j++) {
				for(int k = 0; k<a.length; k++) {
					
					c[i][k] += a[i][k]*b[k][j];
				}
			}
		}
		
		for(int[] n : c) {
			System.out.println(Arrays.toString(n));
		}

	}

}
