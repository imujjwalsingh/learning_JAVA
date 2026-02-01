package regex;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Demo9 {

	public static void main(String[] args) {
		
		String exp = "ab{1,2}";
		String s = "ababbabbbb";
		
		Pattern p = Pattern.compile(exp);
		Matcher m = p.matcher(s);
		
		while (m.find()) System.out.println(m.group());

	}

}
