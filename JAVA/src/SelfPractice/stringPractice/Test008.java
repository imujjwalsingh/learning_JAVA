package SelfPractice.stringPractice;

public class Test008 {

	public static void main(String[] args) {
		
		String s = "javadev";
		char[] ch = s.toCharArray();
		
		int count = 0;
		
		for(int i = 0; i < s.length()-1; i++) {
			
			if(ch[i] == 'a' || ch[i] == 'e' || ch[i] == 'i' || ch[i] == 'o' || ch[i] == 'u') {
				count++;
				ch[i] = ' ';
			}
		}
		
		if(count >= 3) {
			System.out.println(ch);
		}
		else System.out.println(s);

	}

}
