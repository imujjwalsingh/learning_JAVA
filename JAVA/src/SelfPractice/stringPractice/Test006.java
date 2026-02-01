package SelfPractice.stringPractice;

// Hello World -> He121 W2r3d

public class Test006 {

	public static void main(String[] args) {
		
		String s = "Hello World";
		
		char[] ch = s.toCharArray();
		
		for(int i = 0; i < s.length()-1; i++) {
			if(ch[i] == ' ' || (ch[i] >= '0' && ch[i] <= '9')) continue;
			
			char count = '1';
			
			for(int j = i+1 ; j <s.length(); j++) {
				
				if(ch[i] == ch[j]) {
					ch[j] = ++count;
				}
				
			}
			
			if(count > '1') ch[i] = '1';
		}
		
		System.out.println(ch);

	}

}
