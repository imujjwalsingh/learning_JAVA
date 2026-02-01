package regex;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Demo4 {

	public static void main(String[] args) {
		
		String exp = "a[ab]a";
		String s = "ababaaabbab";
		
		Pattern p = Pattern.compile(exp);
		Matcher m = p.matcher(s);
		
		while(m.find()) System.out.println(m.group());

	}

}
