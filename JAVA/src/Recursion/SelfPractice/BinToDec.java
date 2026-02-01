package Recursion.SelfPractice;
import java.util.Scanner;

public class BinToDec {

	public static void main(String[] args) {
		
		System.out.println("Enter a number:");
		Scanner sc=new Scanner (System.in);
		
		int bin = sc.nextInt();
		
		System.out.println(decimal(bin, 0, 1));

	}
	
	public static int decimal(int bin, int dec, int p) {
		
		if (bin == 0) return dec;
		
		dec += (bin%10)*p;
		
		return decimal(bin/10, dec, p*2);
	}

}
