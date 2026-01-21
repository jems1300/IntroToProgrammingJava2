//This is going to be a subclass of Crustacean
public class Krill extends Crustacean {
    public Krill() {
        super(); //<-- Look up definition again
        //Allows referencing the parent class
    }

    //This going to be non-abstract
    public String swim() {
        return "It can in-fact swim\nYou must run. It knows";
    }

}
