public class Item implements Comparable<Item> { //I implemented the Comparable interface so my Sorting would work
    private String name;
    private int quantity;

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

    @Override
    public String toString() {
        return "This is a(n) " + name +". " +
                "You have " + quantity + " of these.";
    }

    public boolean equals (Object otherItem) {
        Item index = (Item) otherItem; //This casts to the appropriate type
        //return this.name == index.name;
        // if (this.name != index.name) <-- I had use != mistakenly, != is used for comparing locations, where equals()
        //checks their contents (i think?)
        if (this.name.equals(index.name)) {
            return true;
        }
        else
            return false;
    }

    public int compareTo(Item otherItem) {
        return name.compareToIgnoreCase(otherItem.name);
//        int item = name.compareToIgnoreCase(otherItem.name);
//        if (item == 0) {
//            System.out.println("The names match");
//        }
//        return Integer.compare(item, 0);
    }
}
