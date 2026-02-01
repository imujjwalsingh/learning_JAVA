package regex;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Demo6 {

	public static void main(String[] args) {
		
		String exp = "[0-9][a-z][^A-Z]";
		String s = "2eR66uuu4bb";
		
		Pattern p = Pattern.compile(exp);
		Matcher m = p.matcher(s);
		
		while(m.find()) System.out.println(m.group());

	}

}
