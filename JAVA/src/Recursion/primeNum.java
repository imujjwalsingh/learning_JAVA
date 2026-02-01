package Recursion;
import java.util.Scanner;

public class primeNum {

	public static void main(String[] args) {
		
		System.out.println("Enter a number:");
		Scanner sc=new Scanner (System.in);
		
		int n = sc.nextInt();
		
		boolean res = isPrime (n);
		System.out.println(res);
		

	}
	
	static boolean isPrime(int n) {
		return div (n, 2);
	}
	
	static boolean div (int n, int i) {
		
		if (i>n/2) return true;
		if (n%i == 0) return false;
		
		return div(n, i+1);
	}

}
