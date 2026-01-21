import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner UserPass = new Scanner(System.in);
        System.out.println("Please enter your new password");
        String password = UserPass.nextLine();
        char String String val = "abcdefghijklmopqrstuvwxyz";
        if (password.length() < 8)
            System.out.println("A minimum of 8 characters is needed, please try again");
        else
            System.out.println("This is your updated password: " + password);
    }
}