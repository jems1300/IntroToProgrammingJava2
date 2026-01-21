public class Main {
    public static void main(String[] args) {
        // constructor = special method that is called when an object is instantiated (created)
        Human human1 = new Human("Rick", 65, 70);
        Human human2 = new Human("Morgan", 16, 50);

        human1.eat(); // <-- These are methods
        human2.drink();

    }
}