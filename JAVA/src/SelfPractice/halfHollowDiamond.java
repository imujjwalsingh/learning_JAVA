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
class halfHollowDiamond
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
				if (i==1 || j==1 || j==stars)
				{
					System.out.print("*");
				}
				else {
					System.out.print(" ");
				}
				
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
