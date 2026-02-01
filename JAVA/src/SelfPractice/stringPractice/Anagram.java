package SelfPractice.stringPractice;

public class Anagram {

	public static void main(String[] args) {
		
		String a = "keep";
		String b = "peek";
		
		System.out.println(isAnagram(a, b));
		
		

	}
	
	public static boolean isAnagram(String a, String b) {
		
		if(a.length() != b.length()) return false;
		if(a.length() == 0) return true;
		
		char ch = a.charAt(0);
		
		a = a.replace(ch+"", "");
		b = b.replace(ch+"", "");
		
		return isAnagram(a, b);
		
		
	}

}
