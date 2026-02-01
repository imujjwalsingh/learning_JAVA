package Loops;

import java.util.Scanner;

class decToBin 
{
	// program to convert decimal number to binary
	
	public static void main(String[] args) 
	{
		System.out.println("Enter a number :");
		Scanner sc=new Scanner (System.in);
		
		int n = sc.nextInt();
		
		String s = "";
		
		while (n>0)
		{
			int bit = n%2;
			s = bit + s;
			n /= 2;
		}
		System.out.println(s);
	}
}
