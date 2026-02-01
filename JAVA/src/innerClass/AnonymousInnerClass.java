package innerClass;

@FunctionalInterface
interface I1{
	void m1();
}

public class AnonymousInnerClass {

	public static void main(String[] args) {
		
		I1 i = new I1() {

			@Override
			public void m1() {
				System.out.println("m1 in main");
			}
			
			public void m2() {
				System.out.println("m2 in main");
			}
			
		};
		
		i.m1();
//		i.m2();		// CTE
		
	}

}
