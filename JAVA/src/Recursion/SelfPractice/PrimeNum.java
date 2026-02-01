package Recursion.SelfPractice;
import java.util.Scanner;

public class PrimeNum {

	public static void main(String[] args) {
		System.out.println("Enter a number:");
		Scanner sc=new Scanner (System.in);
		
		int n = sc.nextInt();
		
		System.out.println(isPrime(n, 2));
		

	}
	
	public static boolean isPrime(int n, int a) {
		
		if (n<2 || n%a == 0) return false;
		if (a>n/2) return true;
		
		return isPrime(n, a+1);
	}

}
