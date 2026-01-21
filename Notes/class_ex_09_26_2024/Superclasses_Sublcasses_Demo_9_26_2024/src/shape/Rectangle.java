package shape;
import org.w3c.dom.css.Rect;

public class Rectangle extends Shape implements Comparable<Rectangle> {
    private double width;
    private double height;

    //Constructor, however it will be relying on the other classes
    public Rectangle() {
        this.width = 5;
        this.height = 10;
    }

    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    //Just a reminder that a boolean is like a true or false type of thing
    public Rectangle(double width, double height, String color, boolean filled) {
        super(color, filled);
        this.width = width;
        this.height = height;

    }

    public double getWidth() {
        return width;
    }

    public double getHeight() {
        return height;
    }

    public void setWidth(double width) {
        this.width = width;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public double getArea() {
        return width*height;
    }

    public double getPerimeter() {
        return width + 2 * height;
    }

    @Override //As soon as error pops up, this will be a red underline and you will see what the issue is
    public String printState() {
        String state = super.printState();

        state += "\nThe width is " + width + ".\nThe height is " + height + ".";

        return state;
    }

    @Override //Whenever I set up my override
    public boolean equals(Object obj) {
        if (obj instanceof Rectangle) {
            return this.width == ((Rectangle) obj).width &&
                    this.height == ((Rectangle) obj).height;
        }

        return false;
    }

    @Override
    public int compareTo(Rectangle o) {
        if(this.getArea() > o.getArea()) {
            return 1;
        }
        else if (this.getArea() < o.getArea()) {
            return -1;
        }
        else
            return  0;

    }
}
