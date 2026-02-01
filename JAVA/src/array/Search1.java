package array;

/*
 		i/p --> {10,3,5,7,9}  key = 3
 		o/p --> 1 (position of 3)
 		
 */

public class Search1 {

	public static void main(String[] args) {
		
		int [] a = {10,3,5,7,9};
		int key = 9;
		
		System.out.println(linearSearch(a,key));
		

	}
	
	static int linearSearch(int[] a, int key ) {
		
		for (int i = 0; i<a.length; i++) {
			if(a[i] == key) return i;
		}
		
		return -1;
	}

}
