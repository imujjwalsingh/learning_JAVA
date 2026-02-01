package array;

// quick sort practice

import java.util.Arrays;
import java.util.Random;

public class Test5 {

	public static void main(String[] args) {
		Random r = new Random();
		int[] a = new int[10];
		
		for(int i = 0; i< a.length; i++) {
			a[i] = r.nextInt(100);
		}
		
		System.out.println(Arrays.toString(a));
		
		int [] arr = {9,7,6,5,4,3,2,1,8};
		
		sort(a, 0, a.length-1);
		System.out.println(Arrays.toString(a));

	}
	
	static void sort(int[] a, int st, int end) {
		if(st>end) return;
		
		int i = st;
		int j = end;
		
		if(i<=j) {
			int pivot = (st+end)/2;
			while(a[i] < a[pivot]) i++	;
			while(a[j] > a[pivot]) j--	;
			
			int temp = a[i];
			a[i] = a[j];
			a[j] = temp;
			i++;
			j--;
			
		}
		
//		if(i<=j) {
//			
//		}
		
		sort(a, st, j);
		sort(a, i, end);
	}

}
