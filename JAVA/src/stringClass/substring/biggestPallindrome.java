package stringClass.substring;

public class biggestPallindrome extends isPallindrome{

	public static void main(String[] args) {
		
		String s = "malayalam";
		String big = "";
		
		for (int i = 0; i<s.length(); i++) {
			for (int j = i+3; j<s.length(); j++) {
				String str = s.substring(i, j);
				if(allPallindrome(str)) {
					if(str.length()>big.length())
						big = str;
				}
			}
		}
		System.out.println(big);
		
	}

	
}
