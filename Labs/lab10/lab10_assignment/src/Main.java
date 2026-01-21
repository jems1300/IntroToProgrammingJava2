import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String fileName;
        File myFile;

        System.out.print("Please enter the name of the file: ");
        fileName = input.next();
        myFile = new File(fileName);

        try {
            if (myFile.createNewFile()) {
                System.out.println("File creation successful.");
            }
            else {
                System.out.println("File creation unsuccessful");
            }
        }
        catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}


//For writeToFile method, we don't want this to automatically create a file if it doesn't exits, instead
//We need to throw a FileNotFoundException