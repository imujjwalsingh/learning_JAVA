package array;

import java.util.Arrays;

public class SumOf2Arrays2 {

	public static void main(String[] args) {
		
		int [] a = {1,2,3};
		int [] b = {1,2,3,4,5};
		
		int n = a.length < b.length ? a.length : b.length;
		
		for(int i = 0; i < n; i++) {
			if(a.length<b.length)	b[i] += a[i];
			else	a[i] += b[i];
			
		}
		 
//		if (a.length > b.length) System.out.println(Arrays.toString(a));
//		else System.out.println(Arrays.toString(b));
		
		b = a.length > b.length ? a:b;
		System.out.println(Arrays.toString(b));
		
	}

}
