public class Main {
    public static void main(String[] args) {
        Circle myCircle = new Circle(7.5);
        Circle myCircle2 = new Circle(myCircle);
        //myCircle2.setRadius(myCircle.getRadius());

        System.out.println(myCircle.getRadius());
        System.out.println(myCircle.getArea());
        System.out.println(myCircle.getPerimeter());

        myCircle.setRadius(5);

        System.out.println(myCircle.getRadius());
        System.out.println(myCircle.getArea());
        System.out.println(myCircle.getPerimeter());

        System.out.println(myCircle2.getRadius());

        System.out.println(Circle.calcArea(15));
        System.out.println(Circle.calcPerimeter(15));

        doubleRadius(myCircle);

        System.out.println(myCircle.getRadius());
    }

    public static Circle doubleRadius(Circle cir) {
        Circle copy = new Circle(cir);//<-- reference variable
        copy.setRadius(2*copy.getRadius());
        return copy;
    }
}