class Base {
	int num;

	void set(int num) { this.num = num; }

	void show() {
		System.out.println("Show of base");
		System.out.println("Base's num: " + num);
	}
}

class Derived extends Base {
	int num;			// Variable Overriding

	void set(int num1, int num2) {					// Method Overloading
		super.num = num1;
		this.num = num2;
	}

	void show() {
		System.out.println("Inside Derived Show...");
		System.out.println("Derived's num: " + num);
		super.show();								// super. works on any line
	}
}

class FunWithInheritance {
	public static void main(String[] args) {
		Derived d = new Derived();

		d.set(10, 20);
		d.show();
	}
}