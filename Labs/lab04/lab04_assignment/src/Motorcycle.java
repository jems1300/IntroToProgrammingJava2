public class Motorcycle {
    private Tire frontTire;
    private Tire rearTire;

    //Consists of two tires
    public Motorcycle(Tire frontTire, Tire rearTire) {
        this.frontTire = new Tire(frontTire.getPressure());
        this.rearTire = new Tire(rearTire);
        //We want to make this method secure, so we're going have to differentiate from previous assignments
    }

    public Tire getFrontTire() {
        return new Tire(frontTire.getPressure());
    }
    public Tire getRearTire() {
        return new Tire(rearTire.getPressure());
    }
    //-----------------------------------------------------------------------------------
    public void setFrontTire(Tire frontTire) {
        this.frontTire = new Tire(frontTire.getPressure());}

    public void setRearTire(Tire rearTire) {
        this.rearTire = new Tire(rearTire.getPressure());}
}





