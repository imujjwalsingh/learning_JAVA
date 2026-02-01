package Recursion.SelfPractice;
import java.util.Scanner;

//	Program to print perfect number in a range

public class PerfectNumRange {

	public static void main(String[] args) {
		
		System.out.println("Enter a range:");
		Scanner sc=new Scanner (System.in);
		int start = sc.nextInt();
		int end = sc.nextInt();
		
		perfectCheck(start, end);
		
		

	}
	
	public static void perfectCheck(int start, int end) {
		
		if (start>end) return;
		
		if (isPerfect(start)) System.out.println(start);
		
		perfectCheck(start+1, end);
		
	}
	
	public static boolean isPerfect(int n) {
		return isPerfect(n, 1, 0);
	}
	
	public static boolean isPerfect(int n, int i, int sum) {
		
		if (i>n/2) return n==sum;
		
		if (n%i == 0) sum+=i;
		
		return isPerfect(n, i+1, sum);
	}
	
	

}
