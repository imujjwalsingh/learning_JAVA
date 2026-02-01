package array.sorting;

import java.util.Arrays;

public class Sorting5 {

	public static void main(String[] args) {
		
		int[] arr = {1,5,5,6,4,6,5,9,7,6,5,5,6,9,8,7,4,5};
		
		quickSort(arr, 0, arr.length-1);
		
		System.out.println(Arrays.toString(arr));
	}
	
	static void quickSort(int[] a, int low, int high) {
		if(low > high) return;
		
		int i = low;
		int j = high;
		
		int pivot = (i+j)/2;
		
		if(i<j) {
			while(a[i] < a[pivot]) i++;
			while(a[j] > a[pivot]) j--;
		}
		
		if(i<=j) {
			int temp = a[i];
			a[i] = a[j];
			a[j] = temp;
			i++;
			j--;
		}
		
		quickSort(a, low, j);
		quickSort(a, i, high);
	}
	
	

}
