package SelfPractice.stringPractice;

public class removeDuplicateChar {

	public static void main(String[] args) {
		
		String s = "javadev";
		
		char[] ch = s.toCharArray();
		
		for(int i = 0; i < ch.length-1; i++) {
			
			if(ch[i] == '\u0000') continue;
			
			for(int j = i+1; j < ch.length; j++){
				
				if(ch[i] == ch[j]){
					ch[j] = '\u0000';
				}
				
			}
			
		}
		
		System.err.println(ch);

	}

}
