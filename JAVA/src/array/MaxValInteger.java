package array;

public class MaxValInteger {

	public static void main(String[] args) {
		
		int [] a = {1,2,3,4,5,99,2,6,5,89,7,8,99,};
		
		int max = Integer.MIN_VALUE;
		
		for(int n : a ) {
			if(n>max) max = n;
		}
		
		System.out.println(max);

	}

}
