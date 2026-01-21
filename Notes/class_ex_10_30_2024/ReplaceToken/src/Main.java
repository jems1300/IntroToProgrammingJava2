import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        File myFirstFile = new File("Input.txt");
        //File myFirstFile = new File("\\C:\\Users\\elihu\\IdeaProjects\\ReplaceToken\\src\\Input.txt");
        File mySecondFile = new File("Output.txt");

        try (PrintWriter outputFile =
                     new PrintWriter(new FileWriter(mySecondFile, true));
                     Scanner inputFile = new Scanner(myFirstFile)) {
            while (inputFile.hasNext()) {
                String token = inputFile.next();

                if (token.equals("is")) {
                    outputFile.print("was ");
                }
                else {
                    outputFile.print(token + " ");
                }
            }
        }
        catch (IOException | InputMismatchException e) {
            System.out.println("There is an Input Mismatch");
        }
        catch (Exception e) {
            System.out.println("Something went wrong");
        }
    }
}