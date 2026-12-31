package shapes;

public class LaunchCircle {
    public static void main(String[] args) {
        Circle c = new Circle( 4 , "white"); // Create objects
        Circle c1 = new Circle(5, "blue");
        double area = c.getArea(); // what did we do here? we called the method in main
        double area1 =c1.getArea();
        c.setColor("white");
        c1.setColor("blue");
        System.out.println("Area of the Circle is "+ area + " and Area of the Circle2 is " + area1);
    }
} /// It successfully ran the program until now.
