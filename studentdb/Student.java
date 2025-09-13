package studentdb;

public class Student {
	protected String name;
	protected String branch;
	protected int rollNo;
	protected int enrollNo;
	private static int compsCounter = 0;
	private static int itCounter = 0;
	private static int aidsCounter = 0;
	private static int studentCounter = 0;

	public Student() {}

	public Student(String name, String branch) {
		this.name = name;
		this.branch = branch;
	}


	public void setData() {
		if(this.branch.equalsIgnoreCase("Comps")) {
			this.rollNo = ++compsCounter;
		} else if(this.branch.equalsIgnoreCase("IT")) {
			this.rollNo = ++itCounter;
		} else {
			this.rollNo = ++aidsCounter;
		}

		this.enrollNo = ++studentCounter;
	}

	public void setCounter(int startCounter, int startCompsCounter, int startItCounter, int startAiCounter) {
		studentCounter = startCounter;
		compsCounter = startCompsCounter;
		itCounter = startItCounter;
		aidsCounter = startAiCounter;
	}

	public void displayData() {
		System.out.println("Name = " + this.name);
		System.out.println("Branch = " + this.branch);
		System.out.println("Enrollment Number = " + this.enrollNo);
		System.out.println("Roll Number = " + this.rollNo);
		System.out.println("");
	}
}