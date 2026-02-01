package regex;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Test2 {

	public static void main(String[] args) {
		String exp = "[a-z][a-z0-9]+@gmail[.]com";
		String s = "ujjawalkumar2015@gmail.com";
		Pattern p = Pattern.compile(exp);
		Matcher m = p.matcher(s);
		
		if(m.matches())System.out.println("valid");
		else {
			System.out.println("invalid");
		}

	}

}
