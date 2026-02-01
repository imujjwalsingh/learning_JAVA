package SelfPractice.stringPractice;

//count vowels

public class Test002 {

	public static void main(String[] args) {

		String s = "Ujjwal";
		
		int count = 0;
		
		s = s.toLowerCase();
		
		for(int i = 0; i<s.length(); i++) {
			char ch = s.charAt(i);
			if(ch == 'a' || ch =='e' || ch =='i' || ch == 'o' || ch == 'u') count++;
		}
		
		System.out.println(count);
	}

}
