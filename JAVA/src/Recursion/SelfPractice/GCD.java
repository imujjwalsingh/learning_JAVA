package Recursion.SelfPractice;
import java.util.Scanner;

public class GCD {

	public static void main(String[] args) {
		System.out.println("Enter 2 numbers:");
		Scanner sc=new Scanner (System.in);
		
		int num1 = sc.nextInt();
		int num2 = sc.nextInt();
		
		System.out.println(gcd(num1, num2, 1, 0));

	}
	
	public static int gcd(int num1, int num2, int i, int res) {
		if (i>num1 || i>num2) return res;
		if (num1%i == 0 && num2%i==0) res = i;
		return gcd(num1, num2, i+1, res);
	}

}
