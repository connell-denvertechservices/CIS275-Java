
public class Circle {
	//data elements (state)
	private double radius;

	static int numCircles = 0;

	//Constructor(s)
	public Circle() {
		//no-arg constructor
		this.radius = 1.0;
		numCircles = numCircles + 1;
	}

	public Circle(double newRadius) {
		radius = newRadius;
		numCircles = numCircles + 1;
	}

	//behaviors (aka methods)
	public double getArea() {
		return radius * radius * Math.PI;
	}
	//getter for radius 
	public double getRadius() {
		return this.radius;
	}
	
	//setter for radius 
	public void setRadius(double newRadius) {
		if (newRadius > 0 ) {
			this.radius = newRadius;
		} 
	}

	public static int getNumCircles() {
		return numCircles;
	}

}
