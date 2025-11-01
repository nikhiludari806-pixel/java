package programs;
class circle{
	double radius;
	circle(double radius){
		this.radius=radius;
	}
	double area(){
		return Math.PI*radius;
	}
	double circumference() {
		return 2*Math.PI*radius;
	}
}

public class circleAreaCircumference {

	public static void main(String[] args) {
		circle c=new circle(5);
		System.out.println("Area:"+c.area());
		System.out.println("circumference:"+c.circumference());
	}

}
