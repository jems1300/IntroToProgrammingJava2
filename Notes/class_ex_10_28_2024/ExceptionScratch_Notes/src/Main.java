import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //exception = an event that occurs during
        //the execution of a program that disrupts the normal flow of instructions

        Scanner scanner = new Scanner(System.in);
        try {
            scanner = new Scanner(System.in);

            System.out.println("Enter a whole number to divide: ");
            int x = scanner.nextInt();

            System.out.println("Enter a whole number to divide by ");
            int y = scanner.nextInt();

            int z = x / y;

            System.out.println("result; " + z);
            // Dividing by 0 will throw an arithmetic exception, so we'll have to use a try block
            // to circumvent this issue
        } catch (ArithmeticException | InputMismatchException e) {
            System.out.println("GET OOUUUUT");
        }
        //Exception e is a more general thing if we miss something by accident
        catch (Exception e) {
            System.out.println("Something went wrong");
        }
        finally {
            scanner.close();
        }
    }
}