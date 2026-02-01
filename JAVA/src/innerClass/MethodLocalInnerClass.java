package innerClass;

public class MethodLocalInnerClass {

	public static void main(String[] args) {
		
		class M{
			public void add(int a, int b) {
				System.out.println(a+b);
			}
		}
		
		M m = new M();
		m.add(10, 20);

	}

}
