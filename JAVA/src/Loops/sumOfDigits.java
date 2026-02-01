package Loops;

import java.util.Scanner;

class sumOfDigits 

{
	// program to add all the digits of the number n
	
	public static void main(String[] args) 
	{
		System.out.println("Enter a number:");
		Scanner sc=new Scanner(System.in);
		int n = sc.nextInt();
		
		int sum=0;
		
		while (n>0)
		{
			sum += (n%10);
			
			n/=10;
		}
		System.out.println(sum);
	}
}
