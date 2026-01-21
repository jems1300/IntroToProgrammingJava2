public class Item { //<-- This will have an equals and compareTo method
    //The compare method will come from the Comparable interface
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


    @Override
    //IMPORTANT, returns true or not if the names are the same
    public boolean equals (Object otherItem) {
        Item i = (Item) otherItem;
        if (this.name != i.name)
            return false;
        else
            return true;
    }

    public int compareTo(Item otherItem) {
        int item = name.compareToIgnoreCase(otherItem.name);
        if (item == 0) {
            System.out.println("The names match");
        }
        return Integer.compare(item, 0);

    }

}
