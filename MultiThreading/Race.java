class CallMe {
	/*synchronized*/ public void call(String msg) {
		System.out.print("[" + msg);
		try {
			Thread.sleep(250);
		} catch(InterruptedException e) {
			e.printStackTrace();
		}
		System.out.println("]");
	}
}

class Caller implements Runnable {
	CallMe ref;
	String msg;
	Thread t;

	Caller(CallMe ref, String msg) {
		t = new Thread(this);
		this.ref = ref;
		this.msg = msg;
		t.start();
	}

	public void run() {
		synchronized(ref) {
			ref.call(msg);
		}
	}
}

class Race {
	public static void main(String[] args) {
		CallMe c = new CallMe();
		new Caller(c, "Hello");
		new Caller(c, "World");
		new Caller(c, "Synchronized");
	}
}