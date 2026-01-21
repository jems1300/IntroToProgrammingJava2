import java.io.DataInputStream;
import java.io.File;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        InputStream Hello;
        DataInputStream myHello = new DataInputStream(Hello.getClass());
        if (myHello.exists()) {
            System.out.println("I EXIST, I EXIST");
        }

        try (DataInputStream data = new DataInputStream(myHello)) {

        }
//        try(DataInputStream input = new DataInputStream("Hello.class")) {
//
//        }
    }
}