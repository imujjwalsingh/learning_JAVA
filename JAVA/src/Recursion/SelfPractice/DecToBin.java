package Recursion.SelfPractice;
import java.util.Scanner;

// program to convert decimal number to binary number

public class DecToBin {

	public static void main(String[] args) {
		
		System.out.println("Enter a decimal number :");
		Scanner sc=new Scanner (System.in);
		int dec=sc.nextInt();
		
		System.out.println(binary(1, dec, 0));

	}
	
	public static int binary(int a, int num, int bin) {
		if (num==0) return bin;
		bin += (num%2)*a;
		
		return binary(a*10, num/2, bin);
	}

}
