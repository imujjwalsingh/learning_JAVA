package Recursion.SelfPractice;
import java.util.Scanner;

//Program to print pallindrome number in a range

public class PallindromeNumRange {

	public static void main(String[] args) {
		System.out.println("Enter a range");
		Scanner sc=new Scanner (System.in);
		
		int start = sc.nextInt();
		int end = sc.nextInt();
		
		checkPallindrome(start, end);
		

	}
	public static void checkPallindrome(int start, int end) {
		if (start>end) return;
		if (isPallindrome(start)) System.out.println(start);
		
		checkPallindrome(start+1, end);
	}
	
	public static boolean isPallindrome(int start) {
		return isPallindrome (start, 0, start);
	}
	
	public static boolean isPallindrome(int n, int rev, int num) {
		
		if (n == 0) return num == rev;
		
		rev = rev*10 + n%10;
		
		return isPallindrome(n/10, rev, num);
	}

}
