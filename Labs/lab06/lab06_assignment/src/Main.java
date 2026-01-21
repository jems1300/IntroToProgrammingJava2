public class Main {
    public static void main(String[] args) {
        Bug bug = new Bug("Suspiciously Dubious Creature", 12, 80);
        Grasshopper barry = new Grasshopper();

        System.out.println(bug.toString());
        System.out.println(barry.toString());
        System.out.println(barry.jump());
        System.out.println(barry.makeSound());
    }
}