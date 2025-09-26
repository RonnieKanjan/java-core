import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.io.FileNotFoundException;

import studentdb.Student;
import studentdb.RetrieveData;
import studentdb.AddStudentData;
import studentdb.DisplayStudentData;
import studentdb.UpdateStudent;
import studentdb.SearchStudent;
import studentdb.DeleteStudent;
import studentdb.EncryptFile;
import studentdb.DecryptFile;
import studentdb.CalculateCGPA;

class StudentDatabase {
	public static void main(String[] args) {
		try {
			while(true) {
				BufferedReader br = new BufferedReader(new InputStreamReader(System.in));	
				System.out.println("-----------------MENU-----------------------");
				System.out.println("1.Add Data");
				System.out.println("2.Show Data");
				System.out.println("3.Update Student");
				System.out.println("4.Search Student");
				System.out.println("5.Delete Student");
				System.out.println("6.Exit");

				System.out.print("Enter your choice: ");
				int choice = Integer.parseInt(br.readLine());

				switch(choice) {
					case 1: 
							AddStudentData a = new AddStudentData();
							a.addData();
							break;

					case 2:
							DisplayStudentData d = new DisplayStudentData(); 
							d.displayData();
							break;

					case 3:	
							RetrieveData retr = new RetrieveData();
							Student studs[] = retr.getData();

							if(studs == null) {
								System.out.println("Our data has no students!!");
								break;
							}

							UpdateStudent u = new UpdateStudent();
							System.out.print("Enter the enrollment number of student to be searched:");
							u.update(studs, Integer.parseInt(br.readLine()));
							break;

					case 4:	
							RetrieveData r = new RetrieveData();
							Student students[] = r.getData();

							if(students == null) {
								System.out.println("Our data has no students!!");
								break;
							}

							SearchStudent s = new SearchStudent();
							System.out.print("Enter the enrollment number of student to be searched:");
							s.search(students, Integer.parseInt(br.readLine()));
							break;

					case 5:
							RetrieveData ret = new RetrieveData();
							Student stud[] = ret.getData();

							if(stud == null) {
								System.out.println("Our data has no students!!");
								break;
							}

							DeleteStudent del = new DeleteStudent();
							System.out.print("Enter the enrollment number of student to be deleted:");
							del.delete(stud, Integer.parseInt(br.readLine()));
							break;

					case 6: System.exit(1);

					default: 
							System.out.println("Invalid Choice!");
				}
			} 
		} catch(FileNotFoundException e) {
			e.printStackTrace();
		} catch(IOException e) {
			e.printStackTrace();
		} catch(NumberFormatException e) {
			e.printStackTrace();
		}
	}
}