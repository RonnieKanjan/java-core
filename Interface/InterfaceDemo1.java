interface A {
	void methodOne();
	void methodTwo();
}

interface B { void methodThree(); }

interface C extends A, B { void methodFour(); }

class SampleClass implements C {
	public void methodOne() { 
		System.out.println("Method One implemented in Sample Class");
	}
	public void methodTwo() { 
		System.out.println("Method Two implemented in Sample Class");
	}
	public void methodThree() { 
		System.out.println("Method Three implemented in Sample Class");
	}
	public void methodFour() { 
		System.out.println("Method Four implemented in Sample Class");
	}
	void meraMethod() {
		System.out.println("I can create my own new methods");
	}
}

class InterfaceDemo1 {
	public static void main(String[] args) {
		A refA = new SampleClass();
		B refB = new SampleClass();
		SampleClass s = new SampleClass();

		C refC;
		refA.methodOne();
		refA.methodTwo();
		// refA.methodThree();
		// refA.methodFour();
		// refA.meraMethod();

		// refB.methodOne();
		// refB.methodTwo();
		refB.methodThree();
		// refB.methodFour();
		// refB.meraMethod();

		refC = s;

		refC.methodOne();
		refC.methodTwo();
		refC.methodThree();
		refC.methodFour();
		// refC.meraMethod();

		s.methodOne();
		s.methodTwo();
		s.methodThree();
		s.methodFour();
		s.meraMethod();
	}
}