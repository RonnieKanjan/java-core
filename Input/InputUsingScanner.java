import java.util.Scanner;

public class InputUsingScanner {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("Enter your name:");
		String name = scanner.nextLine();

		System.out.print("Enter your age:");
		int age = scanner.nextInt();
		scanner.nextLine();

		System.out.print("Enter your address:");
		String address = scanner.nextLine();

		System.out.print("Enter your percentage:");
		float percentage = scanner.nextFloat();
		scanner.nextLine();

		System.out.println("Welcome " + name);
		System.out.println("You stay at: " + address);
		System.out.println("Your age is: " + age);
		System.out.println("You secured: " + percentage + "%");
	}
}