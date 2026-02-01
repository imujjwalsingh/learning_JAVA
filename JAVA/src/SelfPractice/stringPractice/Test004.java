package SelfPractice.stringPractice;

/*
 
  java is easy  -> avaj si ysae
  
 */

public class Test004 {

	public static void main(String[] args) {
		
		String s = "java is easy";
		
		char[] ch = s.toCharArray();
		
		int i = 0;
		int j = 0;
		
		while(j < s.length()) {
			
			while( j < s.length() && s.charAt(j) != ' ') j++;
			
			int k = j-1;
			
			while(i<k) {
				char temp = ch[i];
				ch[i] = ch[k];
				ch[k] = temp;
				i++;
				k--;
			}
			
			j++;
			i = j;
		}
		
		System.out.println(ch);

	}

}
