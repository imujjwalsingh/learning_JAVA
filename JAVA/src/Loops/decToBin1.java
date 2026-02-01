package Loops;

import java.util.Scanner;

class decToBin1
{
	// program to convert decimal number to binary
	
	public static void main(String[] args) 
	{
		System.out.println("Enter a number :");
		Scanner sc=new Scanner (System.in);
		
		int n = sc.nextInt();
		
		int bin = 0;
		int i=1;
		
		while (n>0)
		{
			int bit = n%2;
			
			bin = bit*i + bin;
			i*=10;
			n /= 2;
		}
		System.out.println(bin);
	}
}
