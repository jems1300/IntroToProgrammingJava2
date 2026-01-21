import javafx.scene.paint.Color;

public class Main {


    Color color = new Color(0.0, 12.0, 1.0);

    public static void main(String[] args) {
        System.out.println(calcFact(7));
        System.out.println(calcFIb(1, 2, 3));
    }


    private static int calcFact(int num) {
        if (num == 0) {
            return 1;
        }
        else {
            return num * calcFact(num - 1);
        }
    }

    private static long calcFIb(int n, long a, long b) {
        if (n == 0) {
            return a;
        }
        else if (n == 1)
            return b;
        else
            return calcFIb(n-1, b, a+ b);
    }
}