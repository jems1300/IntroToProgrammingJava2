import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.FileWriter;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        File myFile = new File("MyTextFile.txt");

        if (myFile.exists()) {
            System.out.println("This file is on your computer system. YOU DUMB FUCK");
        }

//        try (PrintWriter outputFile =
//                     new PrintWriter(new FileWriter(myFile, true))) {
//            outputFile.println("i broke i broke i brokbad skyler get it brakin bad get it vravo bince");
//
//        }
//        catch (IOException e) {
//           System.out.println("Something went wrong while writing to file");
//        }
        try (Scanner inputFile = new Scanner(myFile)) {
            while (inputFile.hasNext()) {
                System.out.println(inputFile.nextLine());
            }
        }
        catch (IOException e) {
            System.out.println("Something went wrong while reading from the file");
        }
   }
}