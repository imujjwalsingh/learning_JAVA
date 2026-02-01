package Recursion;
import java.util.Scanner;

// program to print (n+1)th fibonacci number


public class fibonacciNum {

	public static void main(String[] args) {
		
		System.out.println("Enter a number :");
		
		Scanner sc=new Scanner (System.in);
		
		int n = sc.nextInt();
		
		System.out.println(fib(n-1));

	}
	
	static int fib(int n) {
		
		if (n==0) return 0;
		if (n==1) return 1;
		return fib(n-1)+fib(n-2);
	}

}
