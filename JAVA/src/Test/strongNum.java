package Test;

import java.util.Scanner;

class  strongNum
{
	public static void main(String[] args) 
	{
		System.out.println("Enter a number :");
		Scanner sc=new Scanner (System.in);
		int n = sc.nextInt();
		int sum=0;
		int num = n;
		
		while (n>0)
		{
			int d = n%10;
			int prod=1;
			
			for (int i=1 ; i<=d ; i++ )
			{
				prod *= i;
			}
			sum += prod;
			n/=10;
		}
		if (sum == num)
		{
			System.out.println("Strong number");
		}
		else {
			System.out.println("Not a strong number");
		}
	}
}
