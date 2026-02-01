package Loops;

import java.util.Scanner;

class primeNum 

{
	// program to check whether the number is a prime number or not
	
	public static void main(String[] args) 
	{
		System.out.println("Enter a number : ");
		Scanner sc=new Scanner (System.in);
		int n = sc.nextInt();
		
		boolean flag=true;
		for (int i =2; i<= n/2 ; i++ )
		{
			if (n%i == 0)
			{
				flag = false;
				break;
			}
		}
		if (n>1 && flag)
		{
			System.out.println ("Prime number");
		} else {
			System.out.println ("Not a prime number");
		}
	}
}
