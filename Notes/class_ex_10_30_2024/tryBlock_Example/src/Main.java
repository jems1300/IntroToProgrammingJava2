import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
       // File fileNum = new File("Numbers.txt");
//        if (numFile.exists()) {
//            System.out.println("Exists");
//        }

        float sum = 0;
        try (Scanner scanner = new Scanner(new File("Numbers.txt"))) {
            while (scanner.hasNextLine()) {
                System.out.println(scanner.nextLine());
            }
        } catch (FileNotFoundException e) {
            System.out.println("Something really really went wrong");
        }
        try (Scanner scanner = new Scanner(new File("Numbers.txt"))) {
            while (scanner.hasNextFloat()) {
                sum += scanner.nextFloat();
            }
        } catch (IOException e) {
            System.out.println("Something horribly went wrong");
        }

        System.out.println("Sum: " + sum);

    }
}