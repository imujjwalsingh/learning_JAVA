package Loops;

import java.util.Scanner;

class binToDec 
{
	// program to convert binary to decimal number
	
	public static void main(String[] args) 
	{
		System.out.println("Enter a binary number :");
		
		Scanner sc=new Scanner (System.in);
		
		int bin = sc.nextInt();
		
		int dec=0;
		int p=1;
		
		while (bin > 0)
		{
			int bit = bin%10;
			dec += bit*p;
			p*=2;
			bin/=10;
		}
		System.out.println(dec);
	}
}
