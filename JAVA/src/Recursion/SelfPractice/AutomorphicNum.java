package Recursion.SelfPractice;
import java.util.Scanner;

//program to check for automorphic number

public class AutomorphicNum {

	public static void main(String[] args) {
			
		System.out.println("Enter a number :");
		Scanner sc=new Scanner (System.in);
		
		int n = sc.nextInt();
		
		System.out.println(isAutomorphic(n, n*n));

	}
	
	public static boolean isAutomorphic(int n, int sq) {
		
		if (n==0) return true;
		if (n%10 != sq%10) return false;
		return isAutomorphic(n/10, sq/10);
	
	}

}
