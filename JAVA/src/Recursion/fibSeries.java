package Recursion;
import java.util.Scanner;

public class fibSeries {

	public static void main(String[] args) {
			
		System.out.println("Enter a number:");
		Scanner sc=new Scanner (System.in);
		
		int n = sc.nextInt();
		
		fib(0,1, n);

	}
	
	static void fib(int first, int sec, int count) {
		
		if (count==0) return;
		
		System.out.print(first+" ");
		
		fib (sec, first+sec, count-1);
	}

}
