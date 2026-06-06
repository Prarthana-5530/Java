abstract class Shape
{
	abstract void draw();
}
class Rectangle extends Shape
{
	void draw()
	{
		System.out.println("Drawing a Rectangle");
	}
}
class Circle extends Shape
{
	void draw()
	{
		System.out.println("Drawing a Circle");
	}
}
class Mainshape
{
	public static void main(String args[])
	{
		Shape shape;
		shape = new Rectangle();
		shape.draw();
		shape = new Circle();
		shape.draw();
	}
}