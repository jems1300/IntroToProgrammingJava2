import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double radius;
        boolean invalid = true;

        while (invalid) {
            try {
                System.out.print("Please enter the radius: ");
                radius = input.nextDouble();
                CircleWithException circle = new CircleWithException();

                System.out.println("The area of the circle is " + circle.getArea());

                invalid = false;
            } catch (IllegalArgumentException | ArithmeticException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}