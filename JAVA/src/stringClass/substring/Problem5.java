package stringClass.substring;

public class Problem5 {

	public static void main(String[] args) {
		
		String s = " java      is   easy";
		s = s.trim();
		char[] ch = s.toCharArray();
		String res = "";
		
		for (int i = 0; i<s.length(); i++) {
			
			if(ch[i] != ' ') res+= ch[i];
//			else if(ch[i] == ' ') {
				if (ch[i] == ' ' && ch[i+1] != ' ') res += " ";	
//				if (ch[i] == ' ' && ch[i+1] == ' ') continue;
				
//			}
		}
		
		System.out.print(res);
		
	}

}
