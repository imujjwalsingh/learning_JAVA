package Recursion;

public class PerfectNum {

	public static void main(String[] args) {
			
		System.out.println(isPerfect(6,1,0));

	}
	
	public static boolean isPerfect(int n, int i, int sum) {
		
		if (i>n/2) return n==sum;
		
		if(n%i == 0) sum += i;
		
		return isPerfect (n, i+1, sum);
	}
}
