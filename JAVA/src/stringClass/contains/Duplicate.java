package stringClass.contains;

public class Duplicate {

	public static void main(String[] args) {
		
		String s = "javadev";
		
		System.out.println(removeDuplicate(s));
		
		

	}
	
	public static String removeDuplicate(String s) {
		
		String res = "";
		
		for (int i = 0; i<s.length(); i++) {
			char ch = s.charAt(i);
			if(!res.contains(ch+"")) res += ch;
		}
		
		return res;
	}

}
