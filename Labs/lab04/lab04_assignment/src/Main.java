public class Main {
    public static void main(String[] args) {
        Tire fTire = new Tire(10);
        Tire rTire = new Tire(35);
        Motorcycle bike = new Motorcycle(fTire, rTire);

        //fTire.inflate(25);
        rTire.deflate(3);

        //I think the point is that any average joe can't just put whatever values they want, so the values
        //will remain unchanged.
        Tire newTire = bike.getRearTire();
        newTire.deflate(5);

        System.out.println(bike.getFrontTire().getPressure());
        System.out.println(bike.getRearTire().getPressure());
        //My question, why not (fTire.getPressure())
    }
}