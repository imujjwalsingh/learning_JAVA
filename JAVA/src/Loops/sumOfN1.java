package Loops;

import java.util.Scanner;

class sumOfN1 
{
	// program to print sum of n natural numbers
	public static void main(String[] args) 
		
	{
		System.out.println("Enter a number:");
		
		Scanner sc=new Scanner(System.in);
		
		int n = sc.nextInt();
		
		int sum=0;
		String res = "";
		
		for (int i=1; i<=n ; i++ )
		{
			sum += i;
			res += i;
			
			if (i<n)
			{res += "+";
			}
		}
		
		res += "=";
		res += sum;
		
		System.out.println(res);
	}
}
