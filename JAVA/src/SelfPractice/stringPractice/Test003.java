package SelfPractice.stringPractice;

// convert first letter of each word in a string to capital

public class Test003 {

	public static void main(String[] args) {
		
		String s = "java is easy";
		
		s = s.trim();
		
		char[] ch = s.toCharArray();
		
		for(int i = 0; i < s.length(); i++) {
			
			if(ch[i] >= 'a' && ch[i] <= 'z') {
				
				if(i == 0 || ch[i-1] == ' ') 
					ch[i] -= 32;
			}
			
			
			
		}
		
		System.out.println(ch);
		

	}

}
