package Loops;

import java.util.Scanner;

class primeNumRange 
{
	// program to print prime numbers in a range
	
	public static void main(String[] args) 
	{
		System.out.println("Enter a range : ");
		
		Scanner sc=new Scanner (System.in);
		int start = sc.nextInt();
		int end = sc.nextInt();
		int count = 0;
		
		for (int i = start; i<= end ; i++ )
		{
			if (i<=1)
			{
				continue;
			}
			
			boolean flag = true;
			
			for (int j=2; j<= i/2 ; j++ )
			{
				if (i%j==0)
				{
					flag=false;
					break;
				}
			}
			if (flag)
			{ count++;
			if(count%2 != 0)
				System.out.print(i + "\n");
			}
		}
	}
}
