package stringClass;

public class Pallindrome2 {

	public static void main(String[] args) {
		
		String s = "madam";
		System.out.println(isAnagram(s));
	}
	
	public static boolean isAnagram(String s) {
		int i = 0;
		int j = s.length()-1;
		
		while(i<j) {
			if(s.charAt(i) != s.charAt(j)) return false;
			i++;
			j--;
		}
		return true;
	}

}
