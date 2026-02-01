package codeForcesPractice;

import java.util.Scanner;

public class WayTooLongWords {
	public static void main(String[] args) {
		
		for(int i = 1; i<=4; i++) {
			
			Scanner sc = new Scanner (System.in);
			
			String s = sc.next();
			
			if(s.length() >=10) {
				
				
				char[] ch = s.toCharArray();
				
				String temp = ch[0] + "";
				int count = 0;
				for(int j = 1; j<s.length()-1; j++) {
					count++;
				}
				temp += count;
				temp += s.charAt(s.length()-1);
				
				s = temp;
			}
			
			System.out.println(s);
		
			}
		
	}

}
