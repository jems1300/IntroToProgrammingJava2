import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int num1;
        int num2;
        int quotient;
        boolean invalid = true;

        divisionHandler(10, 0);

        while (invalid) {
            try {
                System.out.print("Please enter the first number; ");
                num1 = input.nextInt();

                System.out.print("Please enter the second number; ");
                num2 = input.nextInt();

                quotient = divide(num1, num2);
                System.out.println("The quotient is " + quotient);
                invalid = false;
            }
            catch (InputMismatchException e) {
                StackTraceElement[] elems = e.getStackTrace();
                System.out.println(elems[0]);
                System.out.println(elems[elems.length-1]);
                input.next();
            }
            catch (ArithmeticException e) {
                StackTraceElement[] elems = e.getStackTrace();
                System.out.println(elems[0]);
                System.out.println(elems[elems.length-1]);
            }
        }
    }

    public static int divide(int num1, int num2) {
        if (num2 == 0) {
            throw new ArithmeticException("Divisor cannot be zero");
            //Imagine you're putting an actual message within the error itself!

            //System.out.println("Divisor cannot use 0");
            //System.exit(1); //Process finished with exit code 1
        }
        return num1 / num2;
    }

    public static int divisionHandler(int num1, int num2) {
        try {
            return num1/num2;
        }
        catch (ArithmeticException e) {
            System.out.println("Divisor cannot be zero");
            return 0;
        }
        finally {
            System.out.println("Method completed");
        }
    }
}

//This is an example on how to get past the division exception, since normally we cannot divide by 0