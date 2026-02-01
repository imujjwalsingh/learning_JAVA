package array;

import java.util.Arrays;

/*
 			i/p --> {1,0,5,0,3,0}
 			
 			o/p --> {0,0,0,1,5,3}
 */

public class Test4 {

	public static void main(String[] args) {
		
		int [] a = {1,0,5,0,3,0};
		int [] b = new int[a.length];
		
		int count = a.length-1;

		for(int i= a.length-1; i>=0; i--) {
			
			if(a[i] !=  0)	{
				b[count] = a[i];
				count--;
			}
		}
		
		System.out.println(Arrays.toString(b));

	}

}
