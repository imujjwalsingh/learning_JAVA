package Loops;

import java.util.Scanner;

class lcm 
{
	// program to print lcm of two numbers
	
	public static void main(String[] args) 
	{
		System.out.println("Enter two numbers : ");
		Scanner sc=new Scanner (System.in);
		int a = sc.nextInt();
		int b = sc.nextInt();
		
		int gcd=1;
		
		for (int i=1; i<=a && i<=b ; i++ )
		{
			if (a%i==0 && b%i==0)
			{
				gcd=i;
			}
		}
		int lcm=a*b/gcd;
		System.out.print(lcm);
	}
}
