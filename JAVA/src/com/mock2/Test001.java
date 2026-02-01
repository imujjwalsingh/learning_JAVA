package com.mock2;

import java.util.Arrays;

public class Test001 {

	public static void main(String[] args) {
		String s = "Ujjwal1";
		
		int i = 0, j= s.length()-1;
		
		char[] ch = s.toCharArray();
		
		while(i<j) {
			char temp = ch[i];
			ch[i] = ch[j];
			ch[j] = temp;
			
			i++;
			j--;
		}
		
		System.out.println(ch);
		System.out.println(Arrays.toString(ch));
	}

}
