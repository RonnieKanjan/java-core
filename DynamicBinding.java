class Base {
	void show() { System.out.println("Show of base..."); }
}

class Derived extends Base {
	void show() { System.out.println("Show of derived..."); }

	void meraMethod() { System.out.println("meraMethod of derived..."); }
}

class DynamicBinding {
	public static void main(String[] args) {
		Base ref;
		Base b1 = new Base();
		Derived d1 = new Derived();

		ref = b1;
		ref.show();

		ref = d1;
		ref.show();
		// ref.meraMethod();			// throws error
	}
}

/**
 * ref -> reference object
 * ref, b1, d1 => memory in stack
 * new Base(), new Derived() => memory in heap
 * Hence stack members are pointing to addresses in heap
 * At ref = d1; ref is of class Base and d1 is of class Derived
 * ref.show() works perfectly because class Base also has a show but ref is now pointing to d1 hence body of d1 is called
 * ref.meraMethod() throws error as Base class does not have any method of that name
 * Pointers in java can only point inside the scope of a program and to the same type as there is no void *
 * A base class reference object can refer to child class obejct but can only access members of base class only. If the derived class overrides the members then the body of derived class is called
 */