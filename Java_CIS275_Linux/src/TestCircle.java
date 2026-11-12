
public class TestCircle {
	//data elements (state)
	
	public static void main(String[] args) {
		Circle c1 = new Circle();
		
		System.out.println(c1.getRadius);
		System.out.println(c1.getArea());

		c1.setRadius(5.0);
		c1.setRadius(-88);
		System.out.println(c1.getRadius);
		System.out.println(c1.getArea());

		//use the constructor that takes a radius
		Circle c2 = new Circle(15);
	
	
		Circle c3 = new Circle(125);
		System.out.println("c2 area: " + c2.getArea());
		System.out.println("c3 area: " + c3.getArea());

		//numCircles is static, so it is shared by all Circle objects
		System.out.println("Number of circles: " + Circle.getNumCircles());
	}
	//

}
