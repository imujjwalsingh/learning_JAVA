package SelfPractice.stringPractice;

public class Test010 {

	public static void main(String[] args) {
		
		String s = "abcdababba";
		
		String key = "ab";
		
		int count = 0;
		
		for(int i = 0; i < s.length()-key.length(); i++) {
			
			for(int j = i+key.length(); j< s.length(); j++) {
				
				String str = s.substring(i, j);
				
				if(str.equals(key)) count++;
				
			}
			
		}
		
		System.out.println(count);

	}

}
