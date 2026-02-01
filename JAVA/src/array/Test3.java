package array;

import java.util.Arrays;

/*
 		i/p -->  {1,0,5,0,3,0}
 		
 		o/p -->  {1,5,3,0,0,0}
 */

public class Test3 {

	public static void main(String[] args) {
		
		int[] a = {1,0,5,0,3,0};
		
		int[] b = new int[a.length];
		
		int count = 0;
		
		for(int i = 0; i<a.length; i++) {
			if(a[i] != 0) {
				b[count] = a[i];
				count ++;
			}
		}
		
		System.out.println(Arrays.toString(b));

	}

}
