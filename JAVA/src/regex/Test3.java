package regex;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Test3 {

	public static void main(String[] args) {

		String exp = "(?=.*[a-z])(?=.*[A-Z])(?=.*[^0-9a-zA-Z]).{4,8}";
		String s = "Tag@12h";
		
		Pattern p = Pattern.compile(exp);
		Matcher m = p.matcher(s);
		
		if(m.matches())System.out.println("valid");
		else {
			System.out.println("invalid");
		}
	}

}
