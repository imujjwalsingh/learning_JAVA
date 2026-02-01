package SelfPractice.stringPractice;

// BOSSSSSSSS -> BOS$S$S$S$

public class Test007 {

	public static void main(String[] args) {
		
		String s = "BOSSSSSSSS";
		
		char[] ch = s.toCharArray();
		
		for(int i = 0; i < s.length()-1; i++) {
			
			if(ch[i] == 'S' && ch[i] == ch[i+1]) {
				ch[i+1] = '$';
			}
			
		}
		
		System.out.println(ch);

	}

}
