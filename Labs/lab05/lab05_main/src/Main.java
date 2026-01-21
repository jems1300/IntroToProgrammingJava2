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

        Pattern pattern;
        Matcher matcher;
        Scanner userInput = new Scanner(System.in);
        String phrase; //Determines what kind of input the user is going to put

        System.out.println(text);
        System.out.println("\n" + "Please enter the matching phrase: ");
        phrase = userInput.nextLine();
        int count=0;
        //It looks for patterns in the strings
        pattern = Pattern.compile(phrase);
        //System.out.println(pattern);
        matcher = pattern.matcher(text);
        //System.out.println(matcher.find());
        while(matcher.find()) {
            count++;
            if (count == 1) { //< It will only run the first time
                System.out.println("the phrase starts"+matcher.start());
                System.out.println(matcher.end());
            }
            text = text.substring(matcher.end());
            matcher = pattern.matcher(text);
            System.out.println(text);
        }
        System.out.println("The phrase appears "+phrase+" appears "+count+" in text");




        //This loop will only continue if the user input actually matches (i think)
        //I don't know how to do this


       // for(int index = 0; index < text.length(); index++) {//needs revision

       // }

    }
}