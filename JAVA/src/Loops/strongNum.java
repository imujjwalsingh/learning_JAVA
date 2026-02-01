package Loops;

import java.util.Scanner;

class strongNum 
{
	// program to check whether the number is a strong number
	
	public static void main(String[] args) 
	{
		
		System.out.println("Enter a number : ");
		Scanner sc=new Scanner (System.in);
		int n = sc.nextInt();
		
		int num=n;
		int sum = 0;
		int fact = 1;
		
		while (n>0)
		{
			int d = n%10;
			fact = 1;
			
			for (int i=1; i<=d ; i++ )
			{
				fact *= i;
			}
			
			sum += fact;
			n /= 10;
		}
		if (sum==num)
		{
			System.out.println("Strong number");
		} else {
			System.out.println("Not a strong number");
		}
	}
}
