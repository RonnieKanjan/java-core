class ThrowThrows {
	static int divide(int num1, int num2) throws ArithmeticException {
		int result;
		System.out.println("Inside divide, going to divide...");
		try {
			result = num1 / num2;
			return result;
		} catch(ArithmeticException e) {
			System.out.println("Caught in divide, as division by 0 occurred");
			System.out.println("I closed the resource here...");
			throw e;
		}
	}

	public static void main(String[] args) {
		int num1 = 12;
		int num2 = args.length;

		System.out.println("Going to call divide...");
		try {
			int res = divide(num1, num2);
			System.out.println("Res = " + res);
		} catch(ArithmeticException e) {
			System.out.println("Caught in main...");
			e.printStackTrace();
		}

		System.out.println("Exiting main...");
	}
}