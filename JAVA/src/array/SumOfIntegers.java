package array;

public class SumOfIntegers {

	public static void main(String[] args) {
		
		int [ ] a = {1,2,3,4,5,6,7,8,9,10};
		
		int sum = 0;
		for(int i = 0; i<a.length; i++) {
			sum += a[i];
		}
		
		System.out.println(sum);
		
		sum = 0;
		
		System.out.println();
		
		for(int n : a) {
			sum += n;
		}
		
		System.out.println(sum);

	}

}
