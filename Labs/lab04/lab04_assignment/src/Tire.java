public class Tire {
    private int pressure;

    public Tire (int pressure) {
        this.pressure = pressure;
    }

    public Tire (Tire tireToCopy) {
        this.pressure = tireToCopy.pressure;
        // State the initial state of the object
        //  we're going to pass the Tire we want to copy

    }

    public int getPressure() {
        return pressure;
    }

    public void inflate(int amount) {
        pressure += amount;
        //Instead of a pure assignment, this will do a combine assignment instead
    }

    public void deflate(int amount) {
        pressure -= amount;
    }
}
