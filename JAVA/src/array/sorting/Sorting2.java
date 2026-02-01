package array.sorting;

import java.util.Arrays;

public class Sorting2 {
	public static void main(String[] args) {
		
		int[] arr = {40,20,50,60,30,10};
		
		bubbleSort(arr);
		
		System.out.println(Arrays.toString(arr));
		
		
		int [] arr2 = {5,6,8,4,2,3,5,4,7,9};
		
		bubbleSort(arr2);
		
		System.out.println(Arrays.toString(arr2));
		
	}
	
	public static void bubbleSort(int[] a ) {
		
		for (int i = 0 ; i<a.length-1 ; i++) {
			
			for(int j = 0; j<a.length-1-i ; j++) {
				
				if(a[j] > a[j+1]) {
					int temp = a[j];
					a[j] = a[j+1];
					a[j+1] = temp;
				}
			}
		}
	}

}
