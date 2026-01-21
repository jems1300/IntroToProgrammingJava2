import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Car model = new Car("Honda Civic", 2016, 32000, 12000);
        Car model2 = new Car("Kia Optima", 2009, 520000, 5000);
        Car model3 = new Car("Ford Fusion", 2020, 15000, 25000);
        Car model4 = new Car("Toyota Corolla", 2023, 10000, 30000);

        int selection;

        System.out.println(model.getName());
        System.out.println(model2.getName());
        System.out.println(model3.getName());
        System.out.println(model4.getName());

        Scanner selection = new Scanner(System.in);
        System.out.print("Please make a selection for further detail");

        //rough draft, need to figure out how to make options selectable








    }
}