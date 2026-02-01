package Recursion;

public class PallindromeNum {

	public static void main(String[] args) {
		
		System.out.println(isPallindrome(121, 121, 0));

	}
	
	public static boolean isPallindrome(int n, int m, int rev) {
		
		if (n==0) return m==rev;
		
		rev = rev*10 + n%10;
		
		return isPallindrome(n/10, m, rev);
	}

}
