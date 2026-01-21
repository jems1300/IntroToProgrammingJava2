public class Car {

    private String name;
    private int year;
    private double mileage;
    private double price;

    Car(String name, int year, double mileage, double price) {
        this.name = name;
        this.year = year;
        this.mileage = mileage;
        this.price = price;
    }

    public String getName() {
        return name;

    }

    public int getYear() {
        return year;
    }

    public double getMileage() {
        return mileage;
    }

    public double getPrice() {
        return price;
    }
}
