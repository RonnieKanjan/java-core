package p1;
public class Protection {
	private int pri_a = 1;
	int a = 2;
	protected int pro_a = 3;
	public int pub_a = 4;

	public Protection() {
		System.out.println("Inside Protection....");
		System.out.println("pri_a = " + pri_a);
		System.out.println("a = " + a);
		System.out.println("pro_a = " + pro_a);
		System.out.println("pub_a = " + pub_a);
	}
}