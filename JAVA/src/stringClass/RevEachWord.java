package stringClass;

public class RevEachWord {

	public static void main(String[] args) {

		String s = "java is easy";
		String rev = "";
		int i = 0, j = 0;
		
		while(j<s.length()) {
		
			while(j<s.length() && s.charAt(j)!= ' ') j++;
			int k = j-1;
			
			while(i<=k) {
				rev+=s.charAt(k);
				k--;
			}
			
			if(j<s.length())
			rev+=" ";
			
			j++;
			i=j;
		}
		System.out.println(rev);
	}

}
