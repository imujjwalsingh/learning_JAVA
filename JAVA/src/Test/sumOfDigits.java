package Test;

import java.util.Scanner;

class sumOfDigits 
{
	public static void main(String[] args) 
	{
		System.out.println("Enter a number :");
		Scanner sc=new Scanner (System.in);
		int n = sc.nextInt();
		
		int sum = 0;
		
		while (n>0)
		{
			int d = n%10;
			sum += d;
			n/=10;
			
			if (n==0)
			{
				if (sum>9)
				{
					n=sum;
					sum = 0;
				}
			}
		}
		System.out.println(sum);
	}
}
