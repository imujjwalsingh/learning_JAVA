package innerClass;

@FunctionalInterface
interface Theatre{
	void popcorn();
}

public class Demo {
	public static void main(String[] args) {
		
		Theatre t = new Theatre() {

			@Override
			public void popcorn() {
				System.out.println("Salted popcorn");
			}
		};
		
		t.popcorn();
		
		new Theatre(){

			@Override
			public void popcorn() {
				System.out.println("peri peri popcorn");
			}
		}.popcorn();
		
		System.out.println(t.getClass().getName());
		
		
		
	}

}
