package array;

import java.util.Arrays;

public class Test2 {

	public static void main(String[] args) {
		
		int[] a = {1,2,3};
		int[] b = {1,2,3,4,5};
		
		int n = 0;
		
		if(a.length<b.length) {
			n= a.length;
			
			for(int i = 0; i<n; i++) {
				b[i] += a[i];
			}
			System.out.println(Arrays.toString(b));
		}
		
		else {
			n=b.length;
			
			for(int i = 0; i<n ; i++) {
				a[i] += b[i];
			}
			System.out.println(Arrays.toString(a));
		}

	}

}
