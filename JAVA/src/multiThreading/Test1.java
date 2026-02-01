package multiThreading;

class Thread1 implements Runnable{

	@Override
	public void run() {
		
		for(char ch = 'A' ; ch<='J' ; ch++) {
			try {
				Thread.sleep(500);
			}catch(InterruptedException e){
				
			}
			
			System.out.println(ch);
		}
	}
	
}

public class Test1 {

	public static void main(String[] args) {
		Thread1 t1 = new Thread1();
		
		Thread t = new Thread(t1);
		t.start();
		
		for(int i = 0; i<=10; i++)
			System.out.println("T1 :" + i);
	}

}
