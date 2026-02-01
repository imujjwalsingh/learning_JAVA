package Recursion.SelfPractice;
import java.util.Scanner;

//Program to print spy number in a range

public class SpyNumRange {

	public static void main(String[] args) {
		
		System.out.println("Enter a range:");
		Scanner sc=new Scanner (System.in);
		int start = sc.nextInt();
		int end = sc.nextInt();
		
		checkSpy(start, end);

	}
	public static void checkSpy(int start, int end) {
		if (start>end) return;
		if (isSpy(start)) System.out.println(start);
		
		checkSpy(start+1, end);
	}
	
	public static boolean isSpy(int start) {
		return isSpy(start, 0, 1);
	}
	
	public static boolean isSpy(int n, int sum, int prod) {
		
		if (n==0) return sum==prod;
		
		sum += n%10;
		prod *= n%10;
		
		return isSpy(n/10, sum, prod);
	}

}
