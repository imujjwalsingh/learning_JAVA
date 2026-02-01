package SelfPractice;

import java.util.Scanner;


/*
		*********
		 *******
		  *****
		   ***
		    *
*/
class  inversePyramid
{
	public static void main(String[] args) 
	{
		System.out.println("Enter size");
		Scanner sc=new Scanner (System.in);
		int n=sc.nextInt();
		
		for (int i=1 ; i<=n ; i++ )
		{
			for (int j=1 ; j<=i-1 ; j++ )
			{
				System.out.print(" ");
			}
			for (int j=1 ; j<=(2*(n-i))-1 ; j++ )
			{
				if (j==1 || j==(2*(n-i)-1) || i==1)
				{
					System.out.print("*");
				}
				else {
					System.out.print(" ");
				}
				
			}
			System.out.println();
		}
	}
}
