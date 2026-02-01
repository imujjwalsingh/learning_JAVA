package Recursion.SelfPractice;

import java.util.Scanner;

public class sumOfDigits2 {

	public static void main(String[] args) {

		Scanner sc = new Scanner (System.in);
		System.out.println("Enter a number :");
		int n = sc.nextInt();
		System.out.println(check(n));
	}
	
	public static int check(int n) {
		if(n<=9) return n;
		return check(sum(n, 0));
	}
	
	public static int sum(int n, int sum) {
		if(n == 0) return sum;
		sum += n%10;
		return sum(n/10, sum);
	}

}
