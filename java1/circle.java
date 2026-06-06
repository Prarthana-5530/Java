class circle_c {
    double radius;
    circle_c() {
        radius = 7; 
    }
    double area() {
        return Math.PI * radius * radius;
    }
}
class circle {
    public static void main(String[] args) {
        circle_c c1 = new circle_c();

        double a = c1.area();
        System.out.println("Area of circle is: " + a);
    }
}