public class Main {
    public static void main(String[] args) {
        Item item = new Item("Book", 5);
        item.increaseQuantity(18);
        item.decreaseQuantity(4);

        System.out.println(item);
    }
}