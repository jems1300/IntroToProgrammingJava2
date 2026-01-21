import java.util.Scanner;

public class Main{
    public static void main(String[] args) {
        Scanner UserInput = new Scanner(System.in);

        System.out.println("Hello, what is your name? ");
        String UserName = UserInput.nextLine();
        System.out.println("How old are you? ");
        int UserAge = UserInput.nextInt();
        UserInput.nextLine(); //<-- This is done because nextLine and NextInt are not strictly compatible, and the next
        //method will skip over the next question unintentionally
        System.out.println("What is your favorite food ");
        String UserFood = UserInput.nextLine();

        System.out.println("Nice to meet you "+UserName+"!");
        System.out.println("You are "+UserAge+" years old");
        System.out.println("You like "+UserFood);
        System.out.println("you must suffer");

    }

}