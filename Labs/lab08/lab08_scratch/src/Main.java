public class Main {
    public static void main(String[] args) {
        Item item = new Item("Shitass", 12);
        Item item2 = new Item("Shitass", 12);

        System.out.println(item.equals(item2));
        //System.out.println(item.compareTo(item2));

    }
}