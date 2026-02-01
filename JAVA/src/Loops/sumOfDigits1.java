package Loops;

import java.util.Scanner;

class sumOfDigits1
{
	public static void main(String[] args) 
	{
		// program to add all digits until the final result is a single digit number
		
		System.out.println("Enter a number : ");
		Scanner sc=new Scanner (System.in);
		int n = sc.nextInt();
		
		int sum = 0;
		while (n>0)
		{
			sum += (n%10);
			n /= 10;
			
			if (n==0)
			{
				if (sum>9)
				{
					n = sum;
					sum = 0;
				}
			}
		}
		System.out.println(sum);
	}
}
