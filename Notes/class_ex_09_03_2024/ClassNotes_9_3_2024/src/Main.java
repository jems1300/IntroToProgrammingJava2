public class Main {
    public static void main(String[] args) {
        Professor bob = new Professor("Bob");

        System.out.println(Professor.getChair());
        //Another way to write it out is bob.getChair, most IDE's discourage it but it works
        System.out.println(bob.getName());
        //Here we used bob instead of Professor, because it is unique with that name onl

        bob.setName("Valentine");

        System.out.println(bob.getName());
    }
}