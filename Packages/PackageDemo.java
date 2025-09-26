package MyFirstPackage;

class Sample {
	Sample() { System.out.println("Hello from Sample"); }
}

public class PackageDemo {
	public static void main(String[] args) {
		System.out.println("Inside main....");
		new Sample();
	}
}