package Operators;

import java.util.Scanner;

class greatestNum
{

	public static void main(String[] args) 
	{
		//program to check greatest of three numbers
		
		System.out.println("Enter three numbers: ");
		
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		int b=sc.nextInt();
		int c=sc.nextInt();
		
		int d = a>b? (a>c? a:c):(b>c?b:c);
		System.out.println("Greatest number is " +d);
	}
}
