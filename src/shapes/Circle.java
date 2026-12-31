package shapes;

public class Circle extends Figure1 {
    //public double radius;
    //public String color; // create two variables double and string

    public Circle() { // create a default constructor without any parameter and assign radius a value of 0 and color white
        //radius = 0;
        //color = "white";
        this(0.0 , "white");

    }
    public Circle(double r, String color) { // create a second constructor using Circle(double r)
        this.radius = r;
        this.color = color;
    }
    // Create a method public String getColor
    public String getColor(){
        return this.color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    //Create another method public double getRadius
    public double getRadius() {
        return this.radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    public double getArea() {
        double area = Math.PI * Math.pow(radius, 2);
        return area;
    }

}
