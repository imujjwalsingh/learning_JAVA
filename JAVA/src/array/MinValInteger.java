package array;

public class MinValInteger {

	public static void main(String[] args) {
		
		int [] a = {3,6,5,42,3,6,4,6,3,5,6,3};
		
		int min = Integer.MAX_VALUE;
		
		for(int n : a) {
			if(n<min) min = n;
		}
		
		System.out.println(min);

	}

}
