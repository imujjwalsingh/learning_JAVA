package multiThreading;

public class Demo04 {

	public static void main(String[] args) {

		String s = "I Love Java";

		for (int i = 0; i < s.length(); i++) {
			System.out.println(s.charAt(i));

			try {
				Thread.sleep(1000);
				;
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
	}

}
