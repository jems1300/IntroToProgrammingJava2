public class Main {
    public static void main(String[] args) {
        String message = "Welcome to Java";
        String msg = new String("Welcome to Java");
        //If you're going to include a string constructor, make sure it has a purpose outside of

        char[] charArray = {'G', 'o', 'o', 'd', ' ', 'd', 'a', 'y'};
        String greeting = new String(charArray);
        System.out.println(greeting);
        greeting = greeting + "!"; //<-- This doesn't modify the original object, this just creates a new obj
        System.out.println(greeting);

        String message2 = "Welcome to Java";

        if (message == msg)
            System.out.println("These strings are shared");
        //Converts strings into int values
        System.out.println(Double.parseDouble("5.44")+10);
        System.out.println(String.valueOf(5.44) +10);

        System.out.println(String.format("%7.2f", 45.556));

        //toCharArray converts string to a char array like demonstrated below
        char[] chars = "Java".toCharArray(); // {'J', 'a', 'v', 'a'}
        System.out.println(chars[0]);

        char[] dest = {'J', 'a', 'v', 'a', '1', '2', '3', '0', '1'};
        "CS3720".getChars(2,6, dest, 4);

        //This is the for loop
        for (char d: dest) {
            System.out.print(d);
        }
        System.out.println();

        System.out.println("Welcome".replace('e', 'A'));

        String[] tokens = "Address: One university Way, San Antonio, TX, 78242".split(", ");

        for (int index = 0; index < tokens.length; index++) {
            tokens[index] = tokens[index].trim();
        }

        for (String token : tokens) {
            System.out.println(token);
        }

        System.out.println("Java is fun*".matches("Java is fun[!.?]"));

        String pin = "1234";
        System.out.println(pin.matches("\\d{4}"));

        String phoneNumber = "800-456-7890";
        System.out.println(phoneNumber.matches("\\d{3}[ -]?\\d{3}[ -]?\\d{4}"));
    }
}