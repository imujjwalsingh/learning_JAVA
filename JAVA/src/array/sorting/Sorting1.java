package array.sorting;

import java.util.Arrays;

public class Sorting1 {

	public static void main(String[] args) {
		
//		int [] a = {1,2,3,4,5};
		
//		System.out.println(a.length);
		
		int [] arr = {5,6,8,4,2,3,5,4,7,9};
		
		System.out.println(Arrays.toString(arr));
		
		selectionSort(arr);
		
		System.out.println("After sorting :");
		System.out.println(Arrays.toString(arr));
		

	}
	
	 static void selectionSort(int[] a) {
		
		for(int i = 0; i<a.length; i++) {
			int minIndex = i;
			
			for(int j = i+1; j<a.length; j++) {
				
				if(a[j] < a[minIndex]) minIndex = j;
			}
			
			int temp = a[minIndex];
			a[minIndex] = a[i];
			a[i] = temp;
		}
	}

}
