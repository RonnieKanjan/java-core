class Customer {
	private int balance;

	Customer(int balance) {
		this.balance = balance;
	}

	synchronized void withdraw(int amount) {
		while(this.balance < amount) {
			System.out.println("Cannot Withdraw! Insufficient Funds!");

			try {
				wait();
			} catch(InterruptedException e) {
				e.printStackTrace();
			}

			System.out.println("Someone notified me...");
		}

		System.out.println("Current Balance: " + balance);
		balance -= amount;
		System.out.println("After withdrawal, new balance = " + balance); 
	}

	synchronized void deposit(int amount) {
		System.out.println("Current Balance: " + balance);
		balance += amount;
		System.out.println("After Deposit, new balance: " + balance);
		notifyAll();
	}

	public String toString() {
		return "Customer " + this.balance;
	}
}

class WithdrawThread implements Runnable {
	private Customer ref;
	private int amount;
	Thread t;

	WithdrawThread(Customer ref, int amount) {
		t = new Thread(this);
		this.ref = ref;
		this.amount = amount;
		t.start();
	}

	public void run() {
		ref.withdraw(amount);
	}
}

class DepositThread implements Runnable {
	private Customer ref;
	private int amount;
	Thread t;

	DepositThread(Customer ref, int amount) {
		t = new Thread(this);
		this.ref = ref;
		this.amount = amount;
		t.start();
	}

	public void run() {
		ref.deposit(amount);
	}
}

public class BankingApplication {
	public static void main(String[] args) {
		Customer c = new Customer(2000);
		WithdrawThread wt1 = new WithdrawThread(c, 15000);
		WithdrawThread wt2 = new WithdrawThread(c, 5000);
		DepositThread dt1 = new DepositThread(c, 120000000);
		// WithdrawThread wt3 = new WithdrawThread(c, 4000);
		// WithdrawThread wt4 = new WithdrawThread(c, 3000);

		try {
			while(wt1.t.isAlive()) { }
			wt2.t.join();
			// wt3.t.join();
			// wt4.t.join();
			dt1.t.join();
		} catch(InterruptedException e) {
			e.printStackTrace();
		}

		System.out.println(c);
	}
}