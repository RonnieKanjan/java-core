class Student {
	int id;
	String name;

	Student(int id, String name) {
		this.id = id;
		this.name = name;
	}

	void display() {
		System.out.println("ID: " + id);
		System.out.println("Name: " + name);
	}
}

public class ArrayOfObjects {
	public static void main(String[] args) {
		Student s[] = new Student[5];

		for(int i = 0; i < s.length; i++) {
			byte character = (byte)(i + 65);
			byte b[] = new Student(i + 1, new String(b));
		}

		for(int i = 0; i < s.length; i++) 
			s[i].display();
		}
}