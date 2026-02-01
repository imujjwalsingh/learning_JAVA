package Test;

import java.util.Scanner;

class  secondSmallestPrime
{
	public static void main(String[] args) 
	{
		System.out.println("Enter a range :");
		Scanner sc=new Scanner (System.in);
		int a = sc.nextInt();
		int b = sc.nextInt();
		
		int count = 0;
		
		for (int i=a ; i<=b ; i++ )
		{
			if (i<=1)
			{
				continue;
			}
			boolean flag=true;
			
			for (int j=2 ; j<= i/2 ; j++ )
			{
				if (i%j == 0)
				{
					flag=false;
					break;
				}
			}
			if (flag)
			{
				count ++;
			}
				if (count == 2)
				{
					System.out.println(i);
					break;
				}
		}
	}
}
