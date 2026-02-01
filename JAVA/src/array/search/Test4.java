package array.search;

public class Test4 {

	public static void main(String[] args) {
		
		int[] a = {10,20,30,40,50};
		int key = 30;
		
		System.out.println(search(a, key));

	}
	
	public static int search(int[] a, int key) {
		int start = 0;
		int end = a.length -1;
		
		while (start<= end) {
			int mid = (start+end)/2;
			
			if(a[mid] == key) return mid;
			
			else if(key<a[mid]) end = mid-1;
			
			else start = mid + 1;
		}
		
		return -1;
		
	}

}
