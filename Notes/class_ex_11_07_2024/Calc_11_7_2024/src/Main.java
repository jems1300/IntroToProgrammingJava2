public class Main {
    public static void main(String[] args) {
        Calculator add = (n1, n2) -> n1 + n2;

        Calculator subtract = (num1, num2) -> num1 - num2;

        System.out.println(add.calculate(10, 5));
        System.out.println(subtract.calculate(10, 5));

    }
}

/*Functional interfaces have very exact specifications, Lambda expressions
further reduce the code needed for event handlers <-- Define more

Event handlers are objects that listen for and respond to specific inputs, like a mouse
click, movement or even window resizing

For Event Handler implementation, private inner classes require the most
work

The best way to approach implementing like
- Several buttons that each have a unique prompt
- One button to submit all the input in a very large form
- A few buttons that have more complex functionality
- Several buttons that all have an identical functionality
*/