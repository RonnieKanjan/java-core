import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class InputSample {
	public static void main(String[] args) {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

		try {
			System.out.print("Enter your name: ");
			String name = br.readLine();

			System.out.print("Enter your age: ");
			int age = Integer.parseInt(br.readLine());

			System.out.print("Enter your percentage: ");
			float percentage = Float.parseFloat(br.readLine());

			System.out.println("Welcome " + name);
			System.out.println("Your age: " + age);
			System.out.println("You secured: " + percentage + "%");
		} catch(IOException e) {
			e.printStackTrace();
		}
	}
}