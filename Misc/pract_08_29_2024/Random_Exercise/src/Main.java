import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Random random = new Random();
        int x = 100000000 + Math.abs(random.nextInt(999999999));
        System.out.println(x);
    }

}