package regex;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Test1 {

	public static void main(String[] args) {
		
		String exp = "[6789][0-9]{9}";
		String s = "9199426987";
		
		Pattern p = Pattern.compile(exp);
		Matcher m = p.matcher(s);
		
		if(m.matches())System.out.println("valid");
		else {
			System.out.println("invalid");
		}

	}

}
