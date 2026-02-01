package stringClass.substring;

/* 		if vowel count > 3, then replace all vowel with _
 
 		javadev ---> j_v_d_v
 		java 	---> java
*/
public class Problem3 {

	public static void main(String[] args) {
		
		String s = "javadev";
		char[] ch = s.toCharArray();
		char[] temp = s.toCharArray();
		int count = 0;
		
		for (int i = 0; i< s.length(); i++) {
			if(ch[i]=='a' || ch[i]=='e' || ch[i]=='i' || ch[i]=='o' || ch[i]=='u'){
				count++;
				temp[i] = '_';
			}
		}
		if(count>=3) System.out.println(temp);
		else System.out.println(ch);
		
	}

}
