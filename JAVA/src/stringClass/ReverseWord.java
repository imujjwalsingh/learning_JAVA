package stringClass;

public class ReverseWord {

	public static void main(String[] args) {

		String s = "java is easy";
		String res = "";
		int i = s.length()-1, j = s.length()-1;
		
		while(j>=0) {
			while(j>=0 && s.charAt(j) != ' ') j--;
			
			int k = j+1;
			while (i>=k) {
				res+= s.charAt(k);
				k++;
			}
			
			if(j>=0) res += " ";
			j--;
			i=j;
		}
		
		System.out.println(res);
		
	}

}
