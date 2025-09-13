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
			fout = new FileOutputStream("./studentdb/students.txt");
			isr = new InputStreamReader(System.in);
			br = new BufferedReader(isr);
			pw = new PrintWriter(fout, true);

			String line = null;

			for(int i = 0; i < students.length; i++) {
				if(students[i].enrollNo == enrollNo) {
					System.out.print("Editted name:");
					students[i].name = br.readLine();

					String oldBranch = students[i].branch;
					System.out.print("Editted branch:");
					students[i].branch = br.readLine();

					if(!students[i].branch.equalsIgnoreCase(oldBranch)) {
						int count = 0;
						for(int j = 0; j < i; j++) {
							System.out.println(students[j].branch);	
							if(students[j].branch.equalsIgnoreCase(students[i].branch)) 
								count++;
						}

						students[i].rollNo = count + 1;
						
						for(int j = i + 1; j < students.length; j++) {
							if(students[j].branch.equalsIgnoreCase(students[i].branch)) 
								students[j].rollNo = students[i].rollNo + 1;
							
							if(students[j].branch.equalsIgnoreCase(oldBranch)) 
								students[j].rollNo = students[j].rollNo - 1;							
						}
					}
				}
			}

			for(int i = 0; i < students.length; i++) { 
				pw.println("Name = " + students[i].name);
				pw.println("Branch = " + students[i].branch); 
				pw.println("Enrollment Number = " + students[i].enrollNo); 
				pw.println("Roll Number = " + students[i].rollNo); 
				pw.println("-------------"); 
			}
			System.out.println("Student Updated Successfully!");		
		} catch(FileNotFoundException e) {
			e.printStackTrace();
		} catch(IOException e) {
			e.printStackTrace();
		} //finally {
		// 	try {
		// 		if(fout != null) 
		// 			fout.close();

		// 		if(br != null)
		// 			br.close();

		// 		if(pw != null)
		// 			pw.close();
		// 	} catch(IOException e) {
		// 		e.printStackTrace();
		// 	}
		// }
	}
}