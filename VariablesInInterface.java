interface SampleInterface { int a = 15; }

class Sample implements SampleInterface {
	void show() {
		// a = 25;
		System.out.println(SampleInterface.a);
	}
}

public class VariablesInInterface {
	public static void main(String[] args) {
		new Sample().show();
	}
}