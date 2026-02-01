package stringClass;

public class ArrangeString {

	public static void main(String[] args) {

		String s = "JspiderS@#6969";
		String uc="", lc="", sc="", num="";
		
		for (int i = 0; i<s.length(); i++) {
			
			char ch = s.charAt(i);
			
			if(ch>='A' && ch<='Z') uc += ch;
			else if(ch>='a' && ch<='z') lc += ch;
			else if(ch>='0' && ch<='9') num += ch;
			else { sc += ch;}
		}
		
		System.out.println(num+sc+lc+uc);
	}

}
