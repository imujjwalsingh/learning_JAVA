package Patterns;

import java.util.Scanner;

/*
		1	2	3	4	5
		10	9	8	7	6
		11	12	13	14	15
		20	19	18	17	16
		21	22	23	24	25
*/

class pattern4 
{
	public static void main(String[] args) 
	{
		System.out.println("Enter size :");
		Scanner sc=new Scanner (System.in);
		
		int n = sc.nextInt();
		
		for (int i=1 ; i<=n ; i++ )
		{
			if (i%2 != 0)
			{
				int x= (i-1)*n;
				for (int j=1 ; j<=n  ; j++ )
				{
					x++;
					System.out.print(x +"\t");
				}
			}
			else
			{
				int x= i*n;
				for (int j=1 ; j<=n ; j++ )
				{
					System.out.print(x +"\t");
					x--;
				}
			}
			System.out.println();
		}
	}
}
