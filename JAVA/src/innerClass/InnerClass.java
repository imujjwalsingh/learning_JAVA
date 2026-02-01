package innerClass;

class X{
	static int i = 10;
	int j = 20;
	final int k = 30;
	public static final int l = 40;
	
	class Y{
		int i = 50;
		
		public void m2() {
			System.out.println(X.i + "\n" + j + "\n" + k + "\n" + l);
		}
	}
}

public class InnerClass {

	public static void main(String[] args) {
		
		X x = new X();
		X.Y y = x.new Y();
		
		y.m2();
		
		System.out.println();
		
		System.out.println(new X().new Y().i);

	}

}
