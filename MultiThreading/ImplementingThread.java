/**
 * Creating by implementing runnable interface
 * class Thread implements Runnable {
  	}
 * interface Runnable {
  		public void run();
 	}
*/

class MyThread implements Runnable {
	public void run() {
		for(int i = 1; i < 11; i++) {
			System.out.println("MyThread: " + i);

			try {
				Thread.sleep(100);
			} catch(InterruptedException e) {
				e.printStackTrace();
			}
		}
	}
}

public class ImplementingThread {
	public static void main(String[] args) {
		MyThread mt1 = new MyThread();
		Thread t1 = new Thread(mt1);

		t1.start();

		for(int i = 10; i > 0; i--) {
			System.out.println("Main Thread: " + i);

			try {
				Thread.sleep(100);
			} catch(InterruptedException e) {
				e.printStackTrace();
			}
		}
	}
}