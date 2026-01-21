//Credit given to my tutor, I would not have figured this out on my own

import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Main {
    public static void main(String[] args) {
        String text = "Four score and seven years ago our fathers brought\n" +
                "forth on this continent, a new nation, conceived in Liberty,\n" +
                "and dedicated to the proposition that all men are created\n" +
                "equal. Now we are engaged in a great civil war, testing\n" +
                "whether that nation, or any nation so conceived and so\n" +
                "dedicated, can long endure. We are met on a great battle-\n" +
                "field of that war. We have come to dedicate a portion of\n" +
                "that field, as a final resting place for those who here gave\n" +
                "their lives that that nation might live. It is altogether\n" +
                "fitting and proper that we should do this. But, in a larger\n" +
                "sense, we can not dedicate -- we can not consecrate -- we\n" +
                "can not hallow -- this ground. The brave men, living and\n" +
                "dead, who struggled here, have consecrated it, far above our\n" +
                "poor power to add or detract. The world will little note,\n" +
                "nor long remember what we say here, but it can never forget\n" +
                "what they did here. It is for us the living, rather, to be\n" +
                "dedicated here to the unfinished work which they who fought\n" +
                "here have thus far so nobly advanced. It is rather for us to\n" +
                "be here dedicated to the great task remaining before us --\n" +
                "that from these honored dead we take increased devotion to\n" +
                "that cause for which they gave the last full measure of\n" +
                "devotion -- that we here highly resolve that these dead\n" +
                "shall not have died in vain -- that this nation, under God,\n" +
                "shall have a new birth of freedom -- and that government of\n" +
                "the people, by the people, for the people, shall not perish\n" +
                "from the earth.";
        /*
        Similar to in-Class assignment, we initialize the scanner, string, pattern and matcher
        instances here so it can be used later on
         */
        Scanner userInput = new Scanner(System.in);
        String phrase;
        Pattern pattern;
        Matcher matcher;

        /*This is where we diverge, as we'll try to cram in everything in a while loop as it repeats
        itself forever until a condition is broken, which is ideal for this assignment.*/
        while(true) { //<-- while(true) is the glue that will actually let this repeat forever
            System.out.println("Please enter a matching phrase: ");
            phrase = userInput.nextLine();
            pattern = Pattern.compile(phrase);
            matcher = pattern.matcher(text);
            int count = 0;
            int lastEnd = 0;
            /*Here, we initialize the count to keep track of the amount of same phrases there are
            and lastEnd actually keeps track of the last end index of the phrase, which will give us
            a hand in modifying the text after the phrase
             */

            /*I had issues with this as apparently the loop would end prematurely once the matcher had found it's match,
            so I had to add in the while(true) to make sure it actually repeats
             */
            while (matcher.find()) {
                count++;
                lastEnd = matcher.end();
            }
            //count++ will increment the phrase count everytime a match is found, and vice verse for lastEnd
            if (count > 0) { //<-- It will only run if a match is found
                System.out.println("The match is true \n" +
                        "Additionally, this phrase has appeared " + count + " time/s in the text");
                /*Here, we modify the original text with a substring and then using the lastEnd (through
                matcher.end) to cut off the text at the end of the last given phrase. I tried using matcher.end
                but given how matcher.find was already being used within the while loop, it was encountering errors
                 */
                text = text.substring(lastEnd);
                System.out.println("Here is the modified text after the phrase:"+ text);
            }
            else {
                System.out.println("The phrase does not match with any existing text \n" +
                        "Exiting...");
                break;
            }
            /*ideally a while loop would break on its own if a condition is not met, but I had to add
            one in manually as it would actually keep going for some reason.
             */
        }
    }
}