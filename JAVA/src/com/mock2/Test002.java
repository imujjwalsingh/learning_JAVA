package com.mock2;

public class Test002 {

	public static void main(String[] args) {
		
		String s = "abcdegghi";
		String check = "AEIOUaeiou";
		
		int count = 0;
		
		for (int i = 0; i<s.length(); i++) {
			if(check.contains(s.charAt(i)+"")) count ++;
		}
		
		System.out.println(count);

	}

}
