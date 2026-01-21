import java.util.ArrayList;
import java.util.Collections;

public abstract class Inventory {
    protected ArrayList<Item> list;

    public Inventory() {
        list = new ArrayList<>();
    }

    public Item getItem(int index) {
        return list.get(index);
    }

    public void removeItem(int index, int qty) {
        Item item = getItem(index); // <-- I'm calling item, then creating a new object to access the index
        if (item.getQuantity() > 0)
            item.decreaseQuantity(qty);
        }
    }
        //Must first get the item specified by the passed in index
        //and decrease its quantity by the amount of qty.

    public void sort() {
        list.compareTo();
    }

    public void addItem(Item item) {
        //
    }
}
