class Box {
	double width;
	double height;
	double depth;

	Box() {
		this(-1);
	}

	Box(double len) {
		// memory dene wala code jo java ne daala
		width = height = depth;
	}

	Box(double width, double height, double depth) {
		this.width = width;
		this.height = height;
		this.depth = depth;
	}

	double volume() {
		return this.width * this.height * this.depth;
	}
}

class BoxWeight extends Box {
	private double weight;

	BoxWeight(double width, double height, double depth, double weight) {
		this.width = width;
		this.height = height;
		this.depth = depth;
		this.weight = weight;
	}

	double getWeight() { return this.weight; }
}

class InheritanceDemo {
	public static void main(String[] args) {
		BoxWeight bw1 = new BoxWeight(1, 2, 3, 4);
		BoxWeight bw2 = new BoxWeight(10, 20, 30, 40);

		System.out.println("Bw1's Volume: " + bw1.volume());
		System.out.println("Bw1's weight: " + bw1.getWeight());

		System.out.println("Bw2's Volume: " + bw2.volume());
		System.out.println("Bw2's weight: " + bw2.getWeight());
	}
}