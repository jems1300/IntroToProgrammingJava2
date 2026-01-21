import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Main {
    public static void main(String[] args) {
        String text = "You're slippin' Jimmy! People don't change! \n" +
                "Slippin' Jimmy I can handle just fine but Slippin Jimmy \n" +
                "with a law degree is like handing a chimpanzee a \n" +
                "a machine gun! THE LAW IS SACRED";

        Scanner userInput = new Scanner(System.in);
        String phrase;
        Pattern pattern;
        Matcher matcher;

        //One issue is that the phrase has to be exactly like the text, no lowercase or lack of special characters
        while(true) {
            System.out.println("Please enter a matching phrase");
            phrase = userInput.nextLine();
            pattern = Pattern.compile(phrase);
            matcher = pattern.matcher(text);
            int count = 0;
            int lastEnd = 0;

            while (matcher.find()) {
                count++;
                lastEnd = matcher.end();
            }
            if (count > 0) {
                text = text.substring(lastEnd);
                System.out.println("The match is true \n" +
                        "The phrase appears " + count+ " time/s in the text");
                System.out.println(text);
            }
            else {
                System.out.println("The phrase does not match with any existing text \n" +
                        "Exiting...");
                break;
            }
        }




    }
}