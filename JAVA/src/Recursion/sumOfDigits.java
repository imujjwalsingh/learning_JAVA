package Recursion;
import java.util.Scanner;

// program to add digits of a number

public class sumOfDigits {

	public static void main(String[] args) {
			
		System.out.println("Enter a number:");
		Scanner sc=new Scanner(System.in);
		
		int n = sc.nextInt();
		
		System.out.println(sum(n));
		
	}
	
	static int sum(int n) {
		
		if (n<=9) return n;
		
		return sum(n/10)+n%10;
	}

}
