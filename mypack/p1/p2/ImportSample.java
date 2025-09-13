package mypack.p1.p2;
public class ImportSample {
	private String msg;
	private int num;

	public ImportSample() {
		System.out.println("Default Constructor of ImportSample");
		msg = "Default Message";
		num = -1;
	}

	public ImportSample(String msg, int num) {
		System.out.println("Param Constructor of ImportSample");
		this.msg = msg;
		this.num = num;
	}

	public void display() {
		System.out.println("Message = " + msg);
		System.out.println("Num = " + num);
	}
}