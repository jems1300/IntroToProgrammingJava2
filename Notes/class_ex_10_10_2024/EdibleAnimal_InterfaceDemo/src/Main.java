public class Main {
    public static void main(String[] args) {
        Animal tiger = new Tiger(); //<-- New tiger object
        Edible chicken = new Chicken(); //<-- Using the interface instead
        Edible orange = new Orange();
        Edible apple = new Apple();
        //Example of using interfaces
        //Methods in interfaces must be public or protected
        //Methods in subclasses must be public
        //Interface and subclass must be able to see methods perform overriding

        System.out.println(tiger.sound());
        System.out.println(((Animal) chicken).sound());
        System.out.println(chicken.howToEat());
        System.out.println(orange.howToEat());
        System.out.println(apple.howToEat());
    }
}