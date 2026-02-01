package Recursion;

import java.util.Scanner;

// display numbers in a range

public class rangeNum {
	
	public static void main(String[] args) {
		
		System.out.println("Enter a number:");
		
		Scanner sc=new Scanner(System.in);
		
		int start = sc.nextInt();
		int end = sc.nextInt();
		
		display(start, end);
	}
	
	static void  display(int start, int end) {
		
		if(start>end)return;
		
		System.out.print(start+" ");
		
		display(start+1, end);
	}

}
