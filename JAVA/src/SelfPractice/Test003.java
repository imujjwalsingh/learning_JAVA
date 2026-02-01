package SelfPractice;

public class Test003 {

	public static void main(String[] args) {
		
		String s = "madam";
		
		System.out.println(isPallindrome(s));

	}
	
	public static boolean isPallindrome(String s) {
		int start = 0;
		int end = s.length()-1;
		
		while(start < end) {
			if(s.charAt(start) != s.charAt(end)) return false;
			start++;
			end--;
		}
		return true;
	}

}
