package stringClass.substring;

public class isPallindrome {

	public static void main(String[] args) {
		
		String s = "malayalam";
		
		for (int i = 0; i<s.length(); i++) {
			for (int j=i+3; j<s.length(); j++) {
				
				String str = s.substring(i, j);
				
				if(allPallindrome(str)) 
					System.out.println(str);
			}
		}
		
		

	}

	public static boolean allPallindrome(String s) {
		
		int i = 0, j = s.length()-1;
		while (i<j) {
			if(s.charAt(i) != s.charAt(j)) return false;
			i++;
			j--;
		}
		return true;
	}
}
