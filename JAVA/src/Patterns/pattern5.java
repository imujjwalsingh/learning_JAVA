package Patterns;

import java.util.Scanner;

/*
		5*4*3*2*1
		5*4*3*2
		5*4*3
		5*4
		5
*/

class  pattern5
{
	public static void main(String[] args) 
	{
		System.out.println("Enter size :");
		Scanner sc=new Scanner (System.in);
		
		int n = sc.nextInt();
		
		for (int i=1 ; i<=n ; i++ )
		{
			for (int j=n ; j>=i ; j-- )
			{
				System.out.print(j);
				if (j>i)
				{
					System.out.print("*");
				}
			}
			System.out.println();
		}
	}
}
