package studentdb;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.FileNotFoundException;
import java.io.BufferedReader;
import java.io.InputStreamReader;

public class RetrieveData {
	public Student[] getData() {
		Student s[] = new Student[50];
		Student storedStudents[] = null;
		int i = 0;

		FileInputStream fis = null;
		InputStreamReader isr = null;
		BufferedReader bfis = null;

		DecryptFile dec = new DecryptFile();
		dec.decrypt();
		
		try {
			fis = new FileInputStream("./studentdb/students.txt");
			isr = new InputStreamReader(fis);
			bfis = new BufferedReader(isr);

			String line = null;

			for(i = 0; i < s.length; i++) {
				s[i] = new Student();
			}

			line = bfis.readLine();
			if(line == null) {
				return null;
			}

			i = 0;
			while(line != null) {
				char idxZero = line.charAt(0);
				int equalIndex = line.indexOf("=");
				String value = line.substring(equalIndex + 2);

				if(idxZero == 'N') {
					s[i].name = value;
				} else if(idxZero == 'E') {
					s[i].enrollNo = Integer.parseInt(value);
				} else if(idxZero == 'B') {
					s[i].branch = value;
				} else if(idxZero == 'R') {
					s[i].rollNo = Integer.parseInt(value);
				} else {
					i++;
				}
				line = bfis.readLine();
			}

			storedStudents = new Student[i];

			for(int k = 0; k < storedStudents.length; k++) {
				storedStudents[k] = new Student();
				storedStudents[k] = s[k];
			}

		} catch(FileNotFoundException e) {
			e.printStackTrace();
		} catch(IOException e) {
			e.printStackTrace();
		}  finally {
		// 	try {
		// 		if(fis != null) 
		// 			fis.close();

		// 		if(bfis != null)
		// 			bfis.close();
		// 	} catch(IOException e) {
		// 		e.printStackTrace();
		// 	}
		}
		
		EncryptFile enc = new EncryptFile();
		enc.encrypt();

		return storedStudents;
	}
}