import java.util.ArrayList;
import java.util.Collections;

public class Main {
    public static void main(String[] args) {
        Rational ration1 = new Rational();
        Rational ration2 = new Rational(15, 6);
        Rational ration3 = new Rational(30, 7);
        ArrayList<Rational> rationals = new ArrayList<>();
        rationals.add(ration1);
        rationals.add(ration2);
        rationals.add(ration3);

        Collections.sort(rationals);

        System.out.println(ration1);
        System.out.println(ration2);
        System.out.println(ration2.divide(ration3));
        System.out.println(rationals);

    }
}