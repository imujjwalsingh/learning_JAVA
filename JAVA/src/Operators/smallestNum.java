package Operators;

import java.util.Scanner;

class smallestNum 
{
	//program to print smallest of three numbers
	
	public static void main(String[] args) 
	{
		System.out.println("Enter 3 numbers:");
		
		Scanner sc=new Scanner(System.in);
		int a = sc.nextInt();
		int b = sc.nextInt();
		int c = sc.nextInt();
		
		int d = a<b? (a<c?a:c):(b<c?b:c);
		
		System.out.println("Smallest number is " +d);
	}
}
