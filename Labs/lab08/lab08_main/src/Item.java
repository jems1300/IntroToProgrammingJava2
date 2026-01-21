public class Item {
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
        return "This is a(n) " + name + ". " +
                "You have " + quantity + " of these.";
    }


    //IMPORTANT, returns true or not if the names are the same
    public boolean equals (Object otherItem) {
        Item i = (Item) otherItem;
        if (this.name != i.name) {
            return false;
        }
        else
            return true;
    }


    // MAJOR REVISION
    public int compareTo(Item otherItem) {
          return name.compareToIgnoreCase(otherItem.name);
//        int item = name.compareToIgnoreCase(otherItem.name);
//        if(item == 0) {
//            System.out.println("The names match");
//        }
//        return Integer.compare(item, 0);

    }

}
