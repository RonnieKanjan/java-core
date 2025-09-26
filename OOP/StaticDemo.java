class StaticSample {
	static int a = 3;
	static int b;

	{
		System.out.println("This is initializer block!");		// invoked when an object is created
	}

	static void set(int x) {
		System.out.println("x = " + x);
		System.out.println("a = " + a);
		System.out.println("b = " + b);
	}

	static {					// invoked whenever the class is loaded
		System.out.println("Inside static initializer block of StaticSample");
		b = a * 4;
	}
}

class StaticDemo {
	{
		System.out.println("Inside block of Static Demo");
	}

	public static void main(String[] args) {
		System.out.println("Inside main...");
		StaticSample s1 = new StaticSample();
		StaticSample s2 = new StaticSample();
		StaticSample.set(10);
		s1.a = 8;
		s2.b = 100;
		s1.set(42);
		StaticSample.a = s1.a + s2.b;
		s2.set(123);
	}

	static {
		System.out.println("Inside static initializer block of StaticDemo");
	}
}