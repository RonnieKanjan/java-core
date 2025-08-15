class Sample {
	private Sample()  {
		System.out.println("Default Sample");
	}

	private Sample(int a) {
		System.out.println("Param Sample");
	}

	static Sample factory() { return new Sample(); }
	static Sample factory(int a) { return new Sample(a); }
}

class FactoryMethods {
	public static void main(String[] args) {
		Sample s1 = Sample.factory();
		Sample s2 = Sample.factory(10);
	}
}