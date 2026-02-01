package stringClass;

public class CaseConversion {

	public static void main(String[] args) {
		
		String s = "UjJwAl";
		
		char[] ch = s.toCharArray();
		
		for( int i = 0; i<ch.length; i++) {
			
			if(ch[i]>='A' && ch[i]<='Z') ch[i] += 32;
			else if(ch[i]>='a' && ch[i]<='z') ch[i] -= 32;
		}
		System.out.println(ch);
	}
}
