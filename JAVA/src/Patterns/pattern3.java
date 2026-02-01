package Patterns;

import java.util.Scanner;

/*
	12345
	54321
	12345
	54321
	12345
*/
class pattern3 
{
	public static void main(String[] args) 
	{
		System.out.println("Enter size :");
		Scanner sc=new Scanner (System.in);
		int n = sc.nextInt();
		
		for (int i=1; i<=n ; i++ )
		{
			if (i%2 != 0)
			{
				for (int j= 1; j<=n ; j++ )
				{
					System.out.print(j);
				}
			} else {
				for (int j=n ; j>=1 ; j-- )
					{
						System.out.print(j);
					}
				}
			System.out.println();
		}
	}
}
