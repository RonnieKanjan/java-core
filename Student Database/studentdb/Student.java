package studentdb;

public class Student {
	protected String name;
	protected String branch;
	protected int rollNo;
	protected int enrollNo;
	protected int sem;
	private static int compsCounter = 0;
	private static int itCounter = 0;
	private static int aidsCounter = 0;
	private static int studentCounter = 0;

	protected static final String subjects[][] = {
		{"Maths", "Physics", "Chemistry", "Mechanics", "BEE", "PCE", "Workshop", "C Programming", "UHV"},
		{"Python", "Maths", "EG", "DS", "NSS", "Workshop", "IKS", "Physics", "Chemistry"}
	};
	
	protected static final float credits[][] = {
		{3, 2.5f, 2.5f, 3, 4, 3, 1, 2, 2},
		{2, 3, 4, 3, 2, 1, 2, 2.5f, 2.5f}
	};

	protected static final int maxMarks[][] = {
		{125, 100, 100, 150, 150, 100, 25, 50, 10},
		{50, 125, 150, 150, 25, 25, 25, 100, 100}
	};

	protected int marksObtained[][] = new int[2][9];

	public Student() {}

	public Student(String name, String branch, int sem) {
		this.name = name;
		this.branch = branch;
		this.sem = sem;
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
}