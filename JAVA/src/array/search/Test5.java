package array.search;

public class Test5 {

	public static void main(String[] args) {
		
		int[ ] a = {10,20,30,40,50};
		int key = 40;
		
		System.out.println(search(0, a.length-1, a, key));

	}
	
	public static int search(int start, int end, int[] a , int key) {
		if(start>end) return -1;
		
		int mid = (start+end)/2;
		
		if(a[mid] == key) return mid;
		
		else if(key<a[mid]) return search(start, mid-1, a, key);
		
		else return search(mid+1, end, a, key);
		
		
	}

}
