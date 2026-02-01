package Recursion;

public class NeonNum {

	public static void main(String[] args) {
		
		System.out.println(isNeon(9, 9*9, 0));

	}
	
	public static boolean isNeon(int n, int sq, int sum) {
		
		if (sq == 0) return n==sum;
		
		sum += sq%10;
		
		return isNeon(n, sq/10, sum);
	}

}
