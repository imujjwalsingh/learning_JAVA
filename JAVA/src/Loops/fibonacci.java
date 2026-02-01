package Loops;

import java.util.Scanner;

class fibonacci
{
	// program to print n fibonacci numbers
	
	public static void main(String[] args) 
	{
		System.out.println("Enter a number : ");
		Scanner sc=new Scanner (System.in);
		int n = sc.nextInt();
		
		int a=0;
		int b=1;
		int c=0;
		
		for (int i=1 ; i <= n ; i++ )
		{
			System.out.print(a + "\t");
			c = a+b;
			a=b;
			b=c;
		}
	}
}
