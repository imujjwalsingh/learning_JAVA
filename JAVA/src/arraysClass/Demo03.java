package arraysClass;

import java.util.Arrays;

// Circle class

public class Demo03 {

	public static void main(String[] args) {
		
		Circle[] a = {	new Circle(30),
						new Circle(50),
						new Circle(10),
						new Circle(40),
						new Circle(20)		};
		
		for(Circle c : a) {
			System.out.println(c);
		}
		
		Arrays.sort(a);
		
		for(Circle c : a) {
			System.out.println(c);
		}
	}

}
