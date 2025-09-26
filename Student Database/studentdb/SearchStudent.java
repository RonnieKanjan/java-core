package studentdb;

public class SearchStudent {
	public void search(Student students[], int enrollNo) {
		for(int i = 0; i < students.length; i++) { 
			if(students[i].enrollNo == enrollNo) {
				System.out.println("Student Found:");
				System.out.println("\nName = " + students[i].name);
				System.out.println("Branch = " + students[i].branch); 
				System.out.println("Enrollment Number = " + students[i].enrollNo); 
				System.out.println("Roll Number = " + students[i].rollNo);
				System.out.println("Semester = " + students[i].sem);
				return; 
			}
		
		} 

		System.out.println("Student was not found in the database");
	}
}