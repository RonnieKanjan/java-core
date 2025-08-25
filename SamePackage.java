package p1;
class SamePackage {
	SamePackage() {
		System.out.println("Inside Same Package....");
		Protection p = new Protection();
		// System.out.println("p.pri_a = " + p.pri_a);
		System.out.println("p.a = " + p.a);
		System.out.println("p.pro_a = " + p.pro_a);
		System.out.println("p.pub_a = " + p.pub_a);
	}
}