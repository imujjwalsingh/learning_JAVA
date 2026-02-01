package Test;

import java.util.Scanner;

class automorphicNum 
{
	public static void main(String[] args) 
	{
		System.out.println("Enter a number :");
		Scanner sc=new Scanner (System.in);
		int n = sc.nextInt();
		
		int num = n*n;
		
		int temp = n;
		int count = 0;
		
		while (temp>0)
		{
			count++;
			temp /= 10;
		}
		
		int a = 1;
		for (int i=1 ; i<=count ; i++ )
		{
			a *= 10;	
		}
		
		num %= a;
		
		if (num == n )
		{
			System.out.println("Automorphic number");
		}
		else {
			System.out.println("Not an automorphic number");
		}
	}
}
