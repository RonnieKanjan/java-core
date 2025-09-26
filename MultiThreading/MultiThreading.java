/**
 * Thread()
 * 
 * public void run()
 * public void start() -> start0() -> native code(C++)
 * public String getName()
 * public void setName(String newName)
 * public void setPriority(int priority) - MIN_PRIORITY(1), NORM_PRIORITY(5), MAX_PRIORITY(10)
 * public int getPriority()
 * static public void sleep(long ms) throws InterruptedException
 */

class MyThread extends Thread {
	MyThread(String name) {
		super(name);
	}

	public void run() {
		for(int i = 1; i <= 10; i++) {
			System.out.println(this + ": " + i);

			try {
				Thread.sleep(1000);
			} catch(InterruptedException e) {
				e.printStackTrace();
			}
		}
	}
}


public class MultiThreading {
	public static void main(String[] args) {
		MyThread m1 = new MyThread("max prio");
		MyThread m2 = new MyThread("min prio");

		m1.setPriority(Thread.MAX_PRIORITY);
		// m1.setPriority(124);
		m2.setPriority(Thread.MIN_PRIORITY);
		m1.start();
		m2.start();

		for(int i = 10; i > 0; i--) {
			System.out.println("Main Thread: " + i);

			try {
				Thread.sleep(500);
			} catch(InterruptedException e) {
				e.printStackTrace();
			}
		}
	}
}