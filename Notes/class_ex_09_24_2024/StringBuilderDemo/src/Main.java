public class Main {
    public static void main(String[] args) {
        StringBuilder builder = new StringBuilder("Welcome to ");

        builder.append("Java!");
        builder.insert(11, "HTML and ");
        builder.deleteCharAt(24);

        System.out.println(builder);
        System.out.println(builder.capacity());
        System.out.println(builder.length());
        System.out.println(builder.charAt(0));

        builder.setLength(50);
        System.out.println(builder);

        builder.setLength(10);
        System.out.println(builder);

        String text = "aA!AaBB?";
        StringBuilder textBuilder = new StringBuilder();

        //for loop
        for (int index = 0; index < text.length(); index++) {
            char textCharacter = text.charAt(index);

            if (Character.isLetterOrDigit(textCharacter)) {
                textBuilder.append(textCharacter);
            }
        }

        //It's only reversing a copy, so you'll need to reference the actual string
        String textReverse = new String(textBuilder.reverse());
        textBuilder.reverse();


        //We need an appropriate method to compare each, like equals()
        if (textBuilder.toString().equals(textReverse)) {
            System.out.println("This is a palindrome");
        }
        else {
            System.out.println("This is not a palindrome");
        }
    }
}