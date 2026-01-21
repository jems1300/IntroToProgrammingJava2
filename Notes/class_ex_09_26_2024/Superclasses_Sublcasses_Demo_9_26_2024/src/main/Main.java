package main;
//This is used to indicate the type of package the file is inside of
import shape.Shape;
import shape.Circle;
import shape.Rectangle;

public class Main {
    public static void main(String[] args) {
        Shape shp1 = new Shape();
        Shape shp2 = new Shape("purple", true );
        Circle cir1 = new Circle(10, "green", false);
        Rectangle rect1 = new Rectangle();
        Rectangle rect2 = (Rectangle) rect1;//This is an example of downcasting
        Object o = new Shape();

        System.out.println(shp1.printState());
        System.out.println(shp1);
        System.out.println(shp2);
        System.out.println(cir1);
        System.out.println("The color is "+cir1.getColor()); //<-- Inherited from the shape class
        System.out.println(rect1.printState());
        System.out.println(o);

        //Biggest benefits to abstraction
        System.out.println("The area is " + rect1.getArea());
        System.out.println(((Circle)shp1.compareTo(cir1));

        rectangles.add(new Rectangle(1, 1));
        rectangles.add(new Rectangle(3, 5));

    }
}