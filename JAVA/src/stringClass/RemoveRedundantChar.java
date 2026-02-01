package stringClass;

public class RemoveRedundantChar {

	public static void main(String[] args) {

		String s = "javadev";
		String res = "";
		char[]ch = s.toCharArray();
		
		for(int i = 0; i<s.length(); i++) {
			
			if(ch[i]==' ') continue;
			
			for(int j= i+1; j<s.length(); j++) {
			
				if(ch[i]==ch[j])	ch[j]=' ';

			}
			
			res += ch[i];
		}
		System.out.println(res);
	}

}
