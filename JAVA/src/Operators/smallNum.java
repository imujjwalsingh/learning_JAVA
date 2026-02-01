package Operators;

import java.util.Scanner;

class smallNum 
{
	public static void main(String[] args) 
	{
		// program to check smallest of two numbers
		System.out.println("Enter two numbers:");
		
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		int b=sc.nextInt();
		
		int c= a>b? b:a;
		
		System.out.println("Smallest number is " +c);
		
	}
}
