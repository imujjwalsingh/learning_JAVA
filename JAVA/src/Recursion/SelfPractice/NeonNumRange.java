package Recursion.SelfPractice;
import java.util.Scanner;

//Program to print neon number in a range

public class NeonNumRange {

	public static void main(String[] args) {
		System.out.println("Enter a range:");
		Scanner sc=new Scanner (System.in);
		
		int start = sc.nextInt();
		int end = sc.nextInt();
		
		checkNeon(start, end);

	}
	
	public static void checkNeon(int start, int end) {
		if (start>end) return;
		
		if (isNeon(start)) System.out.println(start);
		
		checkNeon(start+1, end);
	}
	
	public static boolean isNeon (int start) {
		return isNeon(start, start*start, 0);
		
	}
	public static boolean isNeon(int n, int square, int sum) {
		
		if (square == 0 ) return n==sum;
		
		sum += square%10;
		
		return isNeon(n, square/10, sum);
	}
}
