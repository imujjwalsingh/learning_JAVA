package SelfPractice.stringPractice;

/*
 
  		java is easy -> easy is java
  		
 */

public class Test005 {

	public static void main(String[] args) {
		
		String s = "java is easy";
		
		String res = "";
		
		
		int i = s.length()-1;
		int j = s.length()-1;
		
		
		while(j >= 0) {
			
			while(j>=0 && s.charAt(j) != ' ') j--;
			
			int k = j+1;
			
			while(k<=i) {
				res += s.charAt(k);
				k++;
			}
			
			if(j>=0)
			res += " ";
			
			j--;
			i=j;
			
		}
		
		System.out.println(res);
		
		
		
/*
		char[] ch = s.toCharArray();
		
		int i = s.length()-1;
		int j = s.length()-1;
		
		while(j>=0) {
			
			while(j>=0 && s.charAt(j) != ' ') j--;
			
			int k = j+1;
			
			while(i > k) {
				char temp = ch[i];
				ch[i] = ch[k];
				ch[k] = temp;
				
				i--;
				k++;
			}
			
			j--;
			i = j;
			
		}
		
		System.out.println(ch);
*/
	}

}
