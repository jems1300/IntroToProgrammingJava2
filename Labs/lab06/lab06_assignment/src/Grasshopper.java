public class Grasshopper extends Bug {
    public Grasshopper() {
        name = "Barry the Jazz Musician";
        numOfLegs = 20; //He needs the spare hands to play his instruments
        numOfWings = 1;
    }

    public String jump() {
        return "Hops dangerously";
    }

    public String makeSound() {
        return "Chopin - Nocturne Op.9 No.1";
        //very normal sounds from a bug
    }
}
