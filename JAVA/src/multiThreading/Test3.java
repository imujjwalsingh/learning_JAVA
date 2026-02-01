package multiThreading;

class Tr1 extends Thread{
	
	public void run() {
		for(int i = 0; i<= 10; i++) {
			System.out.println("T1 : " + i);
			try {
				Thread.sleep(500);
			}catch(InterruptedException e) {
				e.printStackTrace();
			}
		}
	}
}

public class Test3 {

	public static void main(String[] args) throws InterruptedException {
		Tr1 t1 = new Tr1();
		t1.setDaemon(true);
		
		t1.start();
		
		for(int i = 0; i<=10; i++) {
			System.out.println("main :" + i);
			if(i == 6) System.out.println(10/0);
			Thread.sleep(500);
		}
	}

}
