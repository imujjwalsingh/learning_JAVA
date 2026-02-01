package stringClass;

// Hello world --> He121 12r3d

public class StringProblem {

	public static void main(String[] args) {

		String s = "hello world";
		char[] ch = s.toCharArray();
		
		for (int i = 0; i<s.length()-1; i++) {
			char count = '1';
			
			if(ch[i]==' ' ||(ch[i]>='0' && ch[i]<='9')) continue;
			
			for (int j= i+1 ; j<s.length(); j++) {
			
				if(ch[i] == ch[j]) {
//					ch[i] = count;
					ch[j] = ++count;
					
				}
			}
			if(count>'1') ch[i] = '1';
		}
		System.out.println(ch);		
	}

}
