class Box {
	private double width;
	private double height;
	private double depth;

	void setData(double w, double h, double d) {
		width = w;
		height = h;
		depth = d;
	}

	double volume() {
		return width * height * depth;
	}

	void display() {
		System.out.println("Box Details:");
		System.out.println("Width = " + width);
		System.out.println("Height = " + height);
		System.out.println(" Depth = " + depth );
	}
}

class BoxDemo {
	public static void main(String args[]) {
		Box b1 = new Box();
		// b1.width = 10;
		// b1.height = 20;             // throws error as vars are private
		// b1.depth = 30;

		b1.setData(10, 20, 30);
		Box b2 = new Box();
		b2.setData(1, 2, 3);
		double vol = b1.volume();
		System.out.println("Volume of Box 1: " + vol);
		System.out.println("Volume of Box 2: " + b2.volume());
		b1.display();
		b2.display();
	}
}