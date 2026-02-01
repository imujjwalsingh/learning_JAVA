package Recursion.SelfPractice;
import java.util.Scanner;

// program to check whether a number is a Strong number or not

public class StrongNum {

	public static void main(String[] args) {
		System.out.println("Enter a number:");
		Scanner sc=new Scanner (System.in);
		
		int n = sc.nextInt();
		System.out.println(isStrong(n, n, 0));
		

	}
	
	public static boolean isStrong(int num, int n, int sum) {
		
		if (n==0) return num==sum;
		
		sum += fact(n%10);
		
		return isStrong(num, n/10, sum);
	}
	
	public static int fact(int a) {
		if (a==0||a==1) return 1;
		return a*fact(a-1);
	}

}
