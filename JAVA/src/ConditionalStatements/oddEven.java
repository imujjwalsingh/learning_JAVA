package ConditionalStatements;

import java.util.Scanner;

class oddEven  
{
	//program to check whether the number is odd or even
	
	public static void main(String[] args) 
	{
		System.out.println("Enter a number:");
		
		Scanner sc=new Scanner (System.in);
		int a = sc.nextInt();
		
		if(a%2==0){
			System.out.println("even");
		}else{
			System.out.println("odd");
		}
	}
}
