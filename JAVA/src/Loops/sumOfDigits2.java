package Loops;

import java.util.Scanner;


class sumOfDigits2 
{
	public static void main(String[] args) 
	{
		System.out.println("Enter a number :");
		Scanner sc=new Scanner (System.in);
		
		int n = sc.nextInt();
		
		int sum = 0;
		do
		{
			while (n>0)
			{
				sum += n%10;
				n /= 10;
			}
			n=sum;
			sum=0;
		}
		while (n>9);
		
		System.out.println(n);
	}
}
