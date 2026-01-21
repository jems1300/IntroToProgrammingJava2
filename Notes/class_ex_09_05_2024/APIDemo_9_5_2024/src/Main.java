import java.util.Date;
import java.util.Random;
import javax.swing.JOptionPane;

public class Main {
    public static void main(String[] args) {
        Date currDate = new Date();

        System.out.println(currDate.getTime()); //<-- the amount of time has passed since 1970
        System.out.println(currDate.toString()); //<-- current date

        Random rand = new Random();
        System.out.println(rand.nextInt()); //<-- Any possible integer value (32 bits size)
        System.out.println(rand.nextDouble()); //<-- floating point number eg. decimals (from 0 to 1)

        String name = JOptionPane.showInputDialog("Please enter your name"); //<-- These are static methods
        JOptionPane.showMessageDialog(null, "Hello "+name+"! Nice to meet you"); //<-- I don't have a parent component
    }
}