package arraysClass;

import java.util.Arrays;

public class Demo05 {

	public static void main(String[] args) {
		
		Emp[] a = {
				new Emp("Ujjwal", 100000),
				new Emp("Prashant", 10000),
				new Emp("Arnab", 20000)
		};
		
		Arrays.sort(a, new SalComp());
		
		for(Emp e : a) {
			System.out.println(e);
		}

	}

}
