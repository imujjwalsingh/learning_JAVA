package SelfPractice;


class B{
	int i;
	int j;
	
	B(int i){
		this.i = i;
	}
	
	B(int i, int j){
		new B(i);
		this.j = j;
	}
}

public class Test2 {
	
	public static void main(String[] args) {
	
		B b1 = new B(10, 20);
		
		System.out.println(b1.i);
		System.out.println(b1.j);

	}

}
