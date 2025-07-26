class Sample {
	Sample() {
		System.out.println("Default Constructor");
	}

	Sample(int a) {
		System.out.println("Parameterized Constructor with one int: " + a);
	}

	Sample(float f) {
		System.out.println("Parameterized Constructor with one float: " + f);
	}

	Sample(int a, float f) {
		System.out.println("Parameterized Constructor having two args");
	}

	Sample(Sample s) {
		System.out.println("This is clone Constructor");
	}
}

class ConstructorOverloading {
	public static void main(String[] args) {
		new Sample();
		new Sample(10);
		new Sample(10, 20);
		// new Sample(10.45); 		// throws compile time error: lossy conversion from double to -
		new Sample((int)10.45);		// double to int
		new Sample((float)10.45);	// double to float
		Sample s1 = new Sample(10.45f);			// float
		new Sample(s1);
	}
}