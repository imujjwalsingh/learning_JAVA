package Methods;

import java.util.Scanner;

class altPrimeNum 
{
	public static void main(String[] args) 
	{
		System.out.println("Enter a range :");
		Scanner sc=new Scanner (System.in);
		
		int start = sc.nextInt();
		int end = sc.nextInt();
		
		displayPrimeNums(start, end);
	}
	static void displayPrimeNums(int start, int end){
		
		int count = 0;
		for (int i=start; i<=end ; i++)
		{
			if (isPrime(i))
			{
				count++;
				if (count%2 != 0)
				{
					System.out.print(i + "  ");
				}
			}
		}
	}
		
		static boolean isPrime(int n){
			if (n<=1)
			{
				return false;
			}
			for (int i = 2 ; i<=n/2 ; i++ )
			{
				if(n%2 == 0) return false;
			}
			return true;
		}
	}

