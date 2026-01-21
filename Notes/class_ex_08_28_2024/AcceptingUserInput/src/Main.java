import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //System.in is a way to access and read data from whatever the user inputs in the console
        Scanner scanner = new Scanner(System.in);

        System.out.println("What is your name? ");
        String name = scanner.nextLine();

        System.out.print("Hello "+name)

    }
}