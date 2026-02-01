package stringClass.substring;

public class smallestPallindrome extends isPallindrome {

	public static void main(String[] args) {
		
		String s = "malayalam";
		String bigPallindrome = s;
		
		for (int i = 0; i< s.length(); i++) {
			for(int j = i+3 ; j<s.length(); j++) {
				String str = s.substring(i, j);
				if(allPallindrome(str)) {
					if(str.length()<bigPallindrome.length()) bigPallindrome = str;
				}
					
			}
		}
		System.out.println(bigPallindrome);

	}

	
}
