package array;

public class Search3 {

	public static void main(String[] args) {
		
		int[] a = {10,20,30,40,50,60};
		int key = 50;
		
		System.out.println(binarySearch(0, a.length-1, a, key));
		

	}
	
	static int binarySearch(int start, int end, int [] a, int key) {
		if(start>end) return -1;
		
		int mid = (start+end)/2;
		if(key == a[mid] ) return mid;
		
		else if(key < a[mid]) return binarySearch(start, mid-1, a, key);
		
		else return binarySearch(mid+1, end, a, key);
	}

}
