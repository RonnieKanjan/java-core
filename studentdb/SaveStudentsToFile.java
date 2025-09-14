package studentdb;

import java.io.IOException;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.FileOutputStream;
import java.io.PrintWriter;
import java.io.FileNotFoundException;

public class SaveStudentsToFile {
	public void saveStudents(Student[] s) {
		FileOutputStream fout = null;
		InputStreamReader isr = null;
		BufferedReader br = null;
		PrintWriter pw = null;

		String filePath = "./studentdb/students.hr";

		try {
			DecryptFile dec = new DecryptFile();
			dec.decrypt();
			
			fout = new FileOutputStream(filePath, true);
			isr = new InputStreamReader(System.in);
			br = new BufferedReader(isr);
			pw = new PrintWriter(fout, true);
			String line = null;
			
			for(int i = 0; i < s.length; i++) { 
				pw.println("Name = " + s[i].name);
				pw.println("Branch = " + s[i].branch); 
				pw.println("Enrollment Number = " + s[i].enrollNo); 
				pw.println("Roll Number = " + s[i].rollNo); 
				pw.println("-------------"); 
			}

			pw.close();

			EncryptFile enc = new EncryptFile();
			enc.encrypt();
		} catch(FileNotFoundException e) {
			
		} catch(IOException e) {
			
		}catch(NullPointerException e) {
			
		} catch(ArrayIndexOutOfBoundsException e) {
			
		} 
	}
}