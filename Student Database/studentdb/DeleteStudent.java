package studentdb;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.FileNotFoundException;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
 
public class DeleteStudent {
	public void delete(Student students[], int enrollNo) {
		FileOutputStream fout = null;
		BufferedReader br = null;
		PrintWriter pw = null;
		try {
			fout = new FileOutputStream("./studentdb/students.hr");
			br = new BufferedReader(new InputStreamReader(System.in));
			pw = new PrintWriter(fout, true);

			String line = null;
			for(int i = 0; i < students.length; i++) { 
				if(students[i].enrollNo == enrollNo) continue;
				pw.println("Name = " + students[i].name);
				pw.println("Branch = " + students[i].branch); 
				pw.println("Enrollment Number = " + students[i].enrollNo); 
				pw.println("Roll Number = " + students[i].rollNo); 
				pw.println("Semester = " + students[i].sem); 
				pw.println("-------------"); 
				
			}
			System.out.println("Student Deleted Successfully!");
			EncryptFile enc = new EncryptFile();
			enc.encrypt();
		} catch(FileNotFoundException e) {
			
		} catch(IOException e) {
			
		}
	}
}