package SelfPractice.stringPractice;

class uniqueChar {
	public static void main(String[] args) {
		
		
		String s = "javadev";
		
		char[] ch = s.toCharArray();
		
		for(int i = 0; i < s.length()-1; i++) {
			
			int count = 0;
			
			if(ch[i] == '\u0000') continue;
			
			for(int j = i+1; j < s.length(); j++) {
				
				if(ch[i] == ch[j]) {
					count++;
					ch[j] = '\u0000';
				}
			}
			
			if(count>0)
			ch[i] = '\u0000';
		}
		
		
		System.out.println(ch);
	}
}
