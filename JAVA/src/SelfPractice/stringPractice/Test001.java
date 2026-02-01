package SelfPractice.stringPractice;

// program to count number of upper case, lower case, numbers and special characters

public class Test001 {

	public static void main(String[] args) {
		
		String s = "Ujjwal@1234";
		
		int uc = 0, lc = 0, sc = 0, num = 0;
		
		for(int i = 0; i<s.length(); i++) {
			char ch = s.charAt(i);
			
			if(ch >= 'a' && ch <= 'z') lc++;
			else if (ch >= 'A' && ch <= 'Z') uc ++;
			else if (ch >= '0' && ch <= '9') num++;
			else sc++;
		}
		
		System.out.println("Upper case : " + uc);
		System.out.println("Lower case : " + lc);
		System.out.println("Numbers : " + num);
		System.out.println("Special characters : " + sc);
		

	}

}
