package SelfPractice;

import java.util.Scanner;
/*

		*
		**
		***
		****
		*****
		****
		***
		**
		*
*/
class halfDiamond
{
	public static void main(String[] args) 
	{
		System.out.println("Enter Size :");
		Scanner sc=new Scanner (System.in);
		int n = sc.nextInt();
		
		int stars = 1;
		for (int i=1 ; i<=n ; i++ )
		{
			for (int j=1 ; j<=stars ; j++ )
			{
				System.out.print("*");
			}
			if (i<=n/2)
			{
				stars++;
			}
			else {
				stars--;
			}
			
			System.out.println();
		}
	}
}
