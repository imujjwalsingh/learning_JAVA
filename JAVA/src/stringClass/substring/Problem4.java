package stringClass.substring;

public class Problem4 {

	public static void main(String[] args) {

		String s = "ababa";
		String key = "aba";
		int count = 0;
		
		for (int i = 0 ; i<=s.length(); i++) {
			for (int j = i+key.length(); j<=s.length(); j++) {
				
				String str = s.substring(i,j);
				
				if(str.length()>key.length())continue;
//				System.out.println(str);
				
				if(str.equals(key)) count++;
				
			}
		}
		System.out.println(count);
	}

}
