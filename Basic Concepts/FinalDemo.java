/**
 * final keyword is used to make constants in Java
 * It is not at all similar to const in C
 * If assigned a value to a variable once, it's value cannot be changed
 * final methods cannot be overriden
 * final classes cannot be inherited
 * final is used on: variables, methods and classes
 * final variables can be of two types: global constants which have the same value for all the objects (PI = 3.14) so we would make such constants static as not making them static will give it memory for every object which is inefficient
 * other are constants which might have different value for different objects in the same class
 */

final class Base {
	final float PI = 3.14F;

	final void show() { System.out.println("Show of base..."); }
}

// class Derived extends Base {		// error: cannot inherit from final Base
// 	void show() { System.out.println("Show of derived..."); } // show() in Derived cannot override show() in Base
// }	

class FinalDemo {
	public static void main(String[] args) {
		Base b = new Base();

		b.show();
		// b.PI = 45;		// error: cannot assign a value to final variable PI
	}
}