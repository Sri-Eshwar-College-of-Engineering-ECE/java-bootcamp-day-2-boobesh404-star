public class Circle {
    // Instance variable
    int radius;

    public Circle(int radius) {
        this.radius = radius;
    }

    public void calculateArea() {
        // Local variables
        double pi = 3.14;
        double area = pi * radius * radius;
        
        System.out.println("Radius = " + radius);
        System.out.println("Area = " + area);
    }

    public static void main(String[] args) {
        Circle circle = new Circle(7);
        circle.calculateArea();
    }
}