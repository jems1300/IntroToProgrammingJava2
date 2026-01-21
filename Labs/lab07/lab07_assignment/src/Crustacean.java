//IMPORTANT NOTE, If the name is italicized, it needs to be abstracted!
public abstract class Crustacean {
    protected String name;
    protected int legs;
    protected boolean claws;

    public Crustacean() {
        name = "Sebastian the Shrimp";
        legs = 6;
        claws = true;
    }

    public Crustacean(String name, int legs, boolean claws) {
        this.name = name;
        this.legs = legs;
        this.claws = claws;
    }

    //Our three getters
    public String getName() {return name;}
    public int getLegs() {return legs;}
    public boolean hasClaws() {return claws;}

    public void setName(String name) {this.name = name;}
    public void setLegs(int legs) {this.legs = legs;}
    public void setClaws(boolean claws) {this.claws = claws;}

    //Look up definition on what this does again
    @Override
    public String toString() {
        return "This crustacean is a(n) "+ name + ".\n"+
                "It has "+legs+ " legs.\n" +
                "It " + (claws ? "has" : "does not have") +
                " claws";
    }

    //Swim is going to be an abstract method
    public abstract String swim();
}
