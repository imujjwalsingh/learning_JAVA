package array;

import java.util.Arrays;

public class SumOf2Arrays {

	public static void main(String[] args) {
		
		int[] a = {1,2,3,4,5,6};
		int[] b = {1,2,3,4,5};
		
		int n = 0;
		
		if(a.length > b.length) {
			
			n = b.length;
			
			for (int i = 0; i<n; i++) {
				a[i] += b[i];
			}
			
			System.out.println(Arrays.toString(a));
		}
		
		else {
			n = a.length;
			
			for(int i = 0; i<n; i++) {
				b[i] += a[i];
			}
			
			System.out.println(Arrays.toString(b));
		}
		
		

	}

}
