

// longest pallindrome substring

package SelfPractice;

public class Test007 {
	
	static int first;
	static int maxLen;

	public static void main(String[] args) {
		
		String s = "babad";
		
		for(int i = 0; i<s.length(); i++) {
			maxLenFinder(s, i, i);
			maxLenFinder(s, i, i+1);
			
		}
		
		System.out.println(s.substring(first, first+maxLen));

	}
	
	public static void maxLenFinder(String s, int left, int right) {
		
		while(left >= 0 && right < s.length() && s.charAt(left)==s.charAt(right)) {
			left--;
			right++;
		}
		
		int len = right-left-1;
		
		if(len>maxLen) {
			maxLen = len;
			first = left+1;
		}
		
	}

}
