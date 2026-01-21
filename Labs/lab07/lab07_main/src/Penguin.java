public class Penguin extends Bird {
    public Penguin() {
        super();
        name = "penguin";
    }

    public String fly() {
        return "The penguin cannot fly";
    }

    public String toString() {
        return "This is a Penguin. Penguins use countershading as camouflage";
    }
    /*I originally included name, but it seems redundant considering we're implying this is just a penguin
    not expecting it to be swapped out a later date
    "This a(n) "+name+". Penguins use countershading as camouflage"*/

    public String swim() {
        return "The penguin can swim around 4 to 7 miles per hour";
    }

    public String eat() {
        return "The penguin eats krill, squid, and small fishes ";
    }
}
//Because Penguing extends Bird, most of the similary named methods are going to override those in Bird