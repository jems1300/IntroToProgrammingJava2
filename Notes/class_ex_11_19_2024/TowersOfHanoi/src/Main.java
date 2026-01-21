import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        int discs = 0;

        System.out.print("How many discs are used? ");
        discs = keyboard.nextInt();

        moveDiscs(discs, discs, 'A', 'B', 'C');
    }

    public static void moveDiscs(int discs, int n, char fromPeg, char toPeg, char tempPeg) {
        if (n == 1) {
            System.out.println("Move disc " + n + " from peg "
                    + fromPeg + " to peg " + toPeg);
        }
        else {
            moveDiscs(discs, n - 1, fromPeg, tempPeg, toPeg);
            System.out.println("Move disc " + n + " from peg "
                    + fromPeg + " to peg " + toPeg);
            moveDiscs(discs, n - 1, tempPeg, toPeg, fromPeg);
        }
    }
}