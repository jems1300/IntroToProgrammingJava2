public class Circle {
    double radius;

    public Circle(){
        this(1);
    }

    public Circle(double radius){
        this.radius  = radius;
    }

    //public Circle(double radius) {
    // radius = radius;
    //} I'm trying to value of the radius parameter and assign to the radius parameter, which is redundant
    //but maybe..

    //public Circle(double radius) {
    // this.radius = radius;
    //}

    public Circle(Circle copy) {
        this(copy.radius); //<-- This is going to give me a numeric value
    } // <-- Look up an explanation for this dumbwad.

    public double getRadius() {
        return radius;
    }

    public double getArea() {
        return Math.PI * radius * radius;
    }

    public double getPerimeter() {
        return Math.PI * 2 * radius;
    }

    //Anytime we can call this method, it basically means that all we're doing for that line
    public void setRadius(double newRadius) {
        radius = newRadius;
    }

    public static double calcArea(double radius) {
        return Math.PI * radius * radius;
    }

    public static double calcPerimeter(double radius) {
        return Math.PI * 2 * radius;
    }
}

