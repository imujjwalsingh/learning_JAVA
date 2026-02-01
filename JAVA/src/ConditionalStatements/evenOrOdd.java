package ConditionalStatements;

import java.util.Scanner;

public class evenOrOdd {

	public static void main(String[] args) {

		Scanner sc = new Scanner (System.in);
		int a = sc.nextInt();
		String res = "";
	
		System.out.println(res = (a%2 == 0)? "even" : "odd");

	}

}
