package Loops;

import java.util.Scanner;

class armstrong 
{
	//program to check whether the number is an armstrong number or not
	
	public static void main(String[] args) 
	{
		System.out.println("Enter a number :");
		Scanner sc=new Scanner (System.in);
		int n = sc.nextInt();
		
		int num=n;
		int count=0;
		
		while (n>0)
		{
			count++;
			n /= 10;
		}
		n=num;
		
		int sum = 0;
		while (n>0)
		{
			int d= n%10;
			int prod =1;
			
			for (int i=1; i<=count ; i++ )
			{
				prod *= d;
			}
			sum += prod;
			n /= 10;
		}
		if (num == sum)
		{
			System.out.println("Armstrong number");
		} else {
			System.out.println("Not an armstrong number");
		}
	}
}
