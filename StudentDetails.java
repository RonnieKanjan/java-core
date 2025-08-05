class Student {
	private int prn, rollNo;
	private static int itCounter, compsCounter, aiCounter, prnCounter;
	String name, branch;

	void setData(String n, String br) {
		name = n;
		branch = br;

		if(br.equals("IT")) {
			rollNo = ++itCounter;
		} else if(br.equals("AI")) {
			rollNo = ++aiCounter;
		} else {
			rollNo = ++compsCounter;
		}

		prn = ++prnCounter;

	}

	void display() {
		System.out.println("\nStudent Details are:");
		System.out.println("Name: " + name);
		System.out.println("PRN: " + prn);
		System.out.println("Roll No.: " + rollNo);
		System.out.println("Branch: " + branch);
	}
}

class StudentDetails {
	public static void main(String[] args) {
		Student s1 = new Student();
		Student s2 = new Student();
		Student s3 = new Student();

		s1.setData("Harshika", "Comps");
		s2.setData("Ronit", "IT");
		s3.setData("Himanshu", "Comps");

		s1.display();
		s2.display();
		s3.display();
	}
}