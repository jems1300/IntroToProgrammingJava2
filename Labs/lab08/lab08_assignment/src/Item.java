// Define a public class named Item
public class Item {
    private String name;
    private int quantity;

    // Constructor to initialize an Item object with a name and quantity
    public Item(String name, int quantity) {
        this.name = name;
        this.quantity = quantity;
    }

    public String getName() {
        return name;
    }

    public int getQuantity() {
        return quantity;
    }

    public void increaseQuantity(int qty) {
        quantity += qty;
    }

    public void decreaseQuantity(int qty) {
        quantity -= qty;
    }

    // Override the toString method to provide a string representation of the Item
    @Override
    public String toString() {
        // Return a formatted string that includes the item's name and quantity
        return "This is a(n) " + name + ". You have " + quantity + " of these.";
    }
}