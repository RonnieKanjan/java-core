package p2;
public class OtherPackage {
	OtherPackage() {
		System.out.println("Inside OtherPackage....");
		p1.Protection p = new p1.Protection();
		// System.out.println("p.pri_a = " + p.pri_a);
		// System.out.println("p.a = " + p.a);
		// System.out.println("p.pro_a = " + p.pro_a);
		System.out.println("p.pub_a = " + p.pub_a);
	}
}