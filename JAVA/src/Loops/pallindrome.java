package Loops;

import java.util.Scanner;

class pallindrome
{
	// program to check whether the number is a pallindrome
	
	public static void main(String[] args) 
	{
		System.out.println("Enter a number :");
		
		Scanner sc=new Scanner (System.in);
		int n = sc.nextInt();
		
		int num=n;
		int rev=0;
		
		while (n>0)
		{
			int rem=n%10;
			
			rev = (rev*10)+rem;
			
			n/=10;
		}
		if (num==rev)
		{
			System.out.println("Pallindrome Number");
		} else {
			System.out.println("Not a pallindrome number");
	}
}
}