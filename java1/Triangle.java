class Triangle
{
	double base;
	double height;
	Triangle()
	{
		this.base=5.0;
		this.height=10.0;
	}
	Triangle(double base,double height){
		this.base = base;
		this.height = height;
	}
	double clacArea()
	{
		return 0.5 * this.base * this.height;
	}
	public static void main(String args[]){
		Triangle dt = new Triangle();
		double area1 = dt.clacArea();
		System.out.println("Area of the default triangle :" +area1);
		Triangle ct = new Triangle(7.5,12.0);
		double area2 = ct.clacArea();
		System.out.println("Area of the default triangle :" +area2);
	}
}