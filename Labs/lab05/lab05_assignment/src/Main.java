import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Main {
    public static void main(String[] args) {
        String text = "Lorem ipsum oder amet, consectetuer adipiscing elit. " +
                "Nec toror fusce rhoncus mus hac himenaeos. Nam neque mus hac felis arcu tempus.";
        Pattern pattern;
        Matcher matcher;
        Scanner input = new Scanner(System.in);
        String phrase;

        System.out.println(text + "\n");

        System.out.println("Enter a phrase to search for: ");
        phrase = input.nextLine();

        pattern = Pattern.compile(phrase);
        matcher = pattern.matcher(text); //<-- Calling the instance, not the object

        if (matcher.find()) {
            System.out.println("The phrase starts at " + matcher.start() + ".");
            System.out.println("The phrase ends just before " + matcher.end() + ".");
        }
    }
}