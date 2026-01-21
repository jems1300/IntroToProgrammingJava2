public class Main {
    public static void main(String[] args) {
        Penguin creature = new Penguin();
        //Bird creature2 = new Bird(); <-- As I tried constructing a class directly from Animal, I ran into an issue
        /* Bird itself is an abstract class and thus cannot be instantiated. I will get the same
        error output if I attempt to run it anyway. Constructing from Bird is kinda redundant because
        Penguin more or less overrides the same methods from Birds and extends from that abstracted class, so you're
        already using the main features from Birds indirectly*/
        System.out.println(creature.toString());
        System.out.println(creature.eat());
        System.out.println(creature.fly());
        System.out.println(creature.swim());

    }
}

