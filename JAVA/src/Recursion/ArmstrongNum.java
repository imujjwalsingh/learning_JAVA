package Recursion;
import java.util.Scanner;

public class ArmstrongNum {

	public static void main(String[] args) {
			
		System.out.println("Enter a number:");
		Scanner sc=new Scanner (System.in);
		
		int n = sc.nextInt();
		int l = (n+"").length();
		
		System.out.println(isArmstrong(n, n, 0, l));
		

	}
	
	public static boolean isArmstrong(int n, int m, int sum, int l) {
		
		if (n==0) return m==sum;
		sum += Math.pow (n%10, l);
		return isArmstrong (n/10, m, sum, l);
	}

}
