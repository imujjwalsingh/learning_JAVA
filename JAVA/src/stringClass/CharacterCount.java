package stringClass;

public class CharacterCount {

	public static void main(String[] args) {

		String s = "UJspiders@#6969/";
		
		int uc=0, lc=0, num=0, sc = 0;
		
		for ( int i = 0 ; i < s.length() ; i++) {
			
			char ch = s.charAt(i);
			if (ch >= 'A' && ch <= 'Z') uc++;
			else if (ch >= 'a' && ch <= 'z') lc++;
			else if (ch >= '0' && ch <= '9') num++;
			else {sc++;};
		}
		System.out.println("Upper case = " + uc);
		System.out.println("Lower case = " + lc);
		System.out.println("Number = " + num);
		System.out.println("Special characters = " + sc);
		
	}

}
