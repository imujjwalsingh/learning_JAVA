package array.sorting;

import java.util.Arrays;

public class Sorting3 {

	public static void main(String[] args) {
		
		int[] a = {5,3,6,7,1,2,3};
		
		insertionSort(a);
		
		System.out.println(Arrays.toString(a));

	}
	
	static void insertionSort(int[] a ) {
		
		for(int i = 1; i<a.length; i++) {
			
			int j = i-1;
			int val = a[i];
			
			while(j>=0 && a[j] > val) {
				a[j+1] = a[j];
				j--;
			}
			
			a[j+1] = val;
		}
	}

}
