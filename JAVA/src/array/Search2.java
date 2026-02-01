package array;

public class Search2 {

	public static void main(String[] args) {
		
		int [] a = {10,15,20,30,40};
		int key = 15;
		
		System.out.println(binarySearch(a, key));

	}
	
	
	static int binarySearch(int[] a, int key) {
		
		int start = 0;
		int end = a.length-1;
		
		while(start<=end) {
			int mid = (start+end)/2;
			
			if(key == a[mid]) return mid;
			
			else if(key < a[mid]) end = mid - 1;
			else start = mid + 1;
		}
		
		return -1;
	}
}
