package ConditionalStatements;

import java.util.Scanner;

class leapYear 
{
	//program to check for leap year
	
	public static void main(String[] args) 
	{
		System.out.println("Enter a year:");
		
		Scanner sc=new Scanner (System.in);
		int a = sc.nextInt();
		
		if(a%400 == 0){System.out.println("leap year");
		}else if (a%4 == 0 && a%100 != 0){
			System.out.println("leap year");
		}else {
			System.out.println("not a leap year");
		}
		
	}
}
