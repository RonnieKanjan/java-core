interface A {
	void methodOne();
	void methodTwo();
}

interface B { void methodThree(); }

class SampleClass implements A, B {
	public void methodOne() { 
		System.out.println("Method One implemented in Sample Class");
	}
	public void methodTwo() { 
		System.out.println("Method Two implemented in Sample Class");
	}
	public void methodThree() { 
		System.out.println("Method Three implemented in Sample Class");
	}
	void meraMethod() {
		System.out.println("I can create my own new methods");
	}
}

class InterfaceDemo {
	public static void main(String[] args) {
		SampleClass s = new SampleClass();
		s.methodOne();
		s.methodTwo();
		s.methodThree();
		s.meraMethod();
	}
}