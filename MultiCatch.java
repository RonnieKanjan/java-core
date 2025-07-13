class MultiCatch {
	public static void main(String[] args) {
		try{
			int num1 = 10;
		int num2 = args.length;
		int result;

		result = num1 / num2;

		System.out.println("Result = "+result);

		int array[] = {10, 20, 30};
		array[num2] = 1001;
		System.out.println("Last line of try...");
		} catch(ArithmeticException e) {
			System.out.println("Cannot divide by zero!");
		} catch(ArrayIndexOutOfBoundsException e) {
			System.out.println("Trying to access index out of range...");
			System.out.println(e);
		}
		System.out.println("Exiting main....");
	}
}