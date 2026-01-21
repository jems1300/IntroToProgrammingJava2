public class Bug {
    protected String name;
    protected int numOfLegs;
    protected int numOfWings;

    public Bug() {
        name = "dragonfly";
        numOfLegs = 4;
        numOfWings = 2;
    }
    //Set up an initial state (Decide what values it's going to use)

    public Bug(String name, int numOfLegs, int numOfWings) {
        this.name = name;
        this.numOfLegs = numOfLegs;
        this.numOfWings = numOfWings;
    }

    public String getName() {
        return name; //<-- See an explanation for this
    }

    public int getNumOfLegs() {
        return numOfLegs;
    }

    public int getNumOfWings() {
        return numOfWings;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setNumOfLegs(int numOfLegs) {
        this.numOfLegs = numOfLegs;
    }

    public void setNumOfWings(int numOfWings) {
        this.numOfWings = numOfWings;
    }

    public String toString () {
        return "This is a(n) "+ name + ".\n" +
                numOfLegs + " legs.\nIt has " + numOfWings +
                " wings.";
    }
}
