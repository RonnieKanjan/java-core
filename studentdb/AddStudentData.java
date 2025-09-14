package studentdb;

import java.io.IOException;
import java.io.BufferedReader;
import java.io.InputStreamReader;
 
public class AddStudentData {
	public void addData() {
		int n;
		int lastenr = 0,lastCC = 0, lastIT = 0, lastAI = 0;

		InputStreamReader isr = null;
		BufferedReader br = null;

		try {
			RetrieveData r = new RetrieveData();

			Student s[] = r.getData();

			if(s != null) {
				lastenr = s[s.length - 1].enrollNo;
			

				for(int i = 0; i < s.length; i++) {
					if(s[i].branch.equalsIgnoreCase("Comps"))
						lastCC = s[i].rollNo;

					if(s[i].branch.equalsIgnoreCase("IT"))
						lastIT = s[i].rollNo;

					if(s[i].branch.equalsIgnoreCase("Aids"))
						lastAI = s[i].rollNo;
				}
			}

		} catch(ArrayIndexOutOfBoundsException e) {

		} catch(NullPointerException e) {

		}

		try {
			isr = new InputStreamReader(System.in);
			br = new BufferedReader(isr);
	
			System.out.print("Enter the number of students you would like to enter: ");
			n = Integer.parseInt(br.readLine());

			Student students[] = new Student[n];

			for(int i = 0; i < n; i++) {
				System.out.print("Enter name for Student" + (i + 1) + ": ");
				String name = br.readLine(); 
				
				System.out.print("Enter branch for Student" + (i + 1) + ": ");
				String branch = br.readLine();
				
				students[i] = new Student(name, branch);
				if(i == 0) students[i].setCounter(lastenr, lastCC, lastIT, lastAI);
				students[i].setData();
			}
	
			SaveStudentsToFile saver = new SaveStudentsToFile();
			saver.saveStudents(students);
		} catch(IOException e) {
			e.printStackTrace();
		} //finally {
		// 	try {
		// 		if(br != null)
		// 			br.close();

		// 		if(isr != null)
		// 			isr.close();
		// 	} catch(IOException e) {
		// 		e.printStackTrace();
		// 	}
		// }
	}
}