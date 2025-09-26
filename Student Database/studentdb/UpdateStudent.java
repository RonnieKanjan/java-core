package studentdb;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.FileNotFoundException;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;

public class UpdateStudent {
	public void update(Student students[], int enrollNo) {
		FileOutputStream fout = null;
		InputStreamReader isr = null;
		BufferedReader br = null;
		PrintWriter pw = null;

		try {
			isr = new InputStreamReader(System.in);
			br = new BufferedReader(isr);

			String line = null;

			for(int i = 0; i < students.length; i++) {
				if(students[i].enrollNo == enrollNo) {
					System.out.print("Editted name:");
					students[i].name = br.readLine();

					System.out.print("Editted branch:");
					students[i].branch = br.readLine();

					System.out.print("Editted sem:");
					students[i].branch = br.readLine();
				}
			}

			int lastOfBranch = 0;

			for(int i = 0; i < students.length; i++) {

				if(students[i].branch.equalsIgnoreCase(students[enrollNo].branch))
					lastOfBranch++;
			}

			students[enrollNo - 1].rollNo = lastOfBranch;

			DecryptFile dec = new DecryptFile();
			dec.decrypt();

			fout = new FileOutputStream("./studentdb/students.hr");
			pw = new PrintWriter(fout, true);

			for(int i = 0; i < students.length; i++) { 
				pw.println("Name = " + students[i].name);
				pw.println("Branch = " + students[i].branch); 
				pw.println("Enrollment Number = " + students[i].enrollNo); 
				pw.println("Roll Number = " + students[i].rollNo); 
				pw.println("Semester = " + students[i].sem); 
				pw.println("-------------"); 
			}
			System.out.println("Student Updated Successfully!");

			EncryptFile enc = new EncryptFile();
			enc.encrypt();		
		} catch(FileNotFoundException e) {
			
		} catch(IOException e) {
			
		} 
	}
}