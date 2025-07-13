class UncaughtException {
	public static void main(String[] args) {
		int num1 = 10;
		int num2 = args.length;
		int result;

		result = num1 / num2;

		System.out.println("Result = "+result);
		System.out.println("Exiting main....");
	}
}