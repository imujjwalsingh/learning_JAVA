package Loops;

import java.util.Scanner;

class perfectNum
{
	// program to check whether the number is a perfect number
	
	public static void main(String[] args) 
	{
		System.out.println("Enter a number : ");
		Scanner sc=new Scanner (System.in);
		int n = sc.nextInt();
		
		int sum=0;
		for (int i = 1; i <= n/2 ; i++ )
		{
			if (n%i == 0)
			{
				sum += i;
			}
		}
		
		if (sum == n )
		{
			System.out.println("Perfect number");
		}else {
			System.out.println("Not a perfect number");
		}
	}
}
