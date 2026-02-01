package array.search;

public class Test3 {

	public static void main(String[] args) {
		
		int[] a = {10, 3, 5, 7, 9};
		int key = 5;
		
		System.out.println(search(a, key));
		
		

	}
	
	public static int search(int[] a, int key) {
		for(int i = 0; i<a.length; i++) {
			if(a[i] == key) return i ;
		}
		return -1;
	}

}
