package stringClass.contains;

public class MIssingVowels {

	public static void main(String[] args) {

		String s = "india";
		String check = "AEIOUaeiou";
		String res = "";
		
		for (int i = 0; i<check.length();i++) {
			
			char ch = check.charAt(i);
			
			if(!s.contains(ch+"")) res+= ch;
		}
		
		System.out.println(res);
	}

}
