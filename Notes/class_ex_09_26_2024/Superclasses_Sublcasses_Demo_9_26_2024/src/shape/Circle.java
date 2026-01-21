package shape;

public class Circle extends Shape {
    //We have to edit the header to get access to methods in shape, this is an example of inheritance!
    //The only restriction is that we can't extend to another class
    private double radius;

    public Circle() {
        radius = 7;
    }

    public Circle(double radius) {
        this.radius = radius;
    }

    //The super has to be the first line in the constructor, no matter what
    public Circle(double radius, String color, boolean filled) {
        super(color, filled); //<-- This will call on shapes constructor, same as this.color etc
        this.filled = filled;
        //color is private, but we have to set the variable in a way that is accessible anyway
    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;

    }

    public double getArea() {
        return Math.PI * radius * radius;
    }

    public double getPerimeter() {
        return 2 * Math.PI * radius;
    }

    @Override
    //Printing out the state of this circle
    public String printState() {
        String state = super.printState();

        state += "\nThe radius is " + radius + ".";

        return state;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj instanceof Circle) {
            return this.radius == ((Circle) obj).radius;
        }

        return false;
    }

    @Override
}
