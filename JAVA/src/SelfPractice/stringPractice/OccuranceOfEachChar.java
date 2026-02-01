package SelfPractice.stringPractice;

public class OccuranceOfEachChar {
	
	public static void main(String[] args) {
		
		String s = "javadev";
		
		char[] ch = s.toCharArray();
		
		for(int i = 0; i<s.length()-1; i++) {
			
			if(ch[i] == '\u0000') continue;
			
			int count = 0;
			
			for(int j = 0; j<s.length(); j++) {
				
				if(s.charAt(i) == s.charAt(j)) {
					
					count++;
					
					ch[j] = '\u0000';
					
				}
				
			}
			
			System.out.println(s.charAt(i) + " = " + count);
		}
		
	}

}
