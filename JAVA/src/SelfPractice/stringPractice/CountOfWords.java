package SelfPractice.stringPractice;

public class CountOfWords {

	public static void main(String[] args) {

		
		String s = "java is easy";
		
		s = s.trim();
		
		int count = 0;
		
		for(int i = 0; i<s.length(); i++){
			
			if(s.charAt(i) >= 'a' && s.charAt(i) <='z') {
				if(i == 0 || (s.charAt(i) != '0' && s.charAt(i-1) == ' ')) count ++;
			}
			
		}
		
		System.out.println(count);
		
		
	}

}
