class StackUnderflowException extends Exception {
	StackUnderflowException(String msg) {
		super(msg);
	}
}

class StackOverflowException extends Exception {
	StackOverflowException(String msg) {
		super(msg);
	}
}

class Stack {
	private int items[];
	private int top;

	{
		top = -1;
	}

	Stack() {
		items = new int[10];
	}

	Stack(int size) throws IllegalArgumentException {
		if(size < 1) {
			throw new IllegalArgumentException("Stack size should at least be 1");
		}
		items = new int[size];
	}

	void push(int element) throws StackOverflowException {
		if(top == items.length - 1) {
			throw new StackOverflowException("Stack Overflow: " + top + ",size: " + items.length);
		}

		items[++top] = element;

		System.out.println("Element pushed...");
	}

	int pop() throws StackUnderflowException{
		if(top == -1) {
			throw new StackUnderflowException("Stack Underflow: " + top + ",size: " + items.length);
		}

		return items[top--];
	}

	void show() {
		if(top == -1) {
			System.out.println("Nothing to show! Stack is empty!");
		}

		System.out.print("Stack: ");

		for(int i = top; i >= 0; i--) {
			System.out.print(items[i] + " ");
		}
	}
}

class StackDemoWithCustomExceptions {
	public static void main(String[] args) {
		Stack s1 = null;
		try {
			s1 = new Stack(-2);
			s1.show();
			s1.push(10);
			s1.push(20);
			s1.push(30);
			s1.show();
			System.out.println("Popped element: " + s1.pop());
			s1.show();
		} catch(StackUnderflowException e) {
			System.out.println(e.getMessage());
		} catch(StackOverflowException e) {
			System.out.println(e.getMessage());
		} catch(Exception e) {
			System.out.println(e.getMessage());
		}

		System.out.println("Exiting main...");
	}
}