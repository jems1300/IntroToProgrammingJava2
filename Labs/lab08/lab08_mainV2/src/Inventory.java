import java.util.ArrayList;
import java.util.Collections;

//My list is not initialized properly so it can't access it
public class Inventory {
    protected ArrayList<Item> list = new ArrayList<>();

    public Item getItem(int index) {
            return list.get(index); //Just retrieves the item
    }

//    public Item getItem(int index) {
        //try {
        // This is what Google and StackOverflow suggested
//        if (list == null || list.isEmpty() || index < 0 || index >= list.size()) {
//            return null; // <-- This is causing an exception
//        } else {
//        return list.get(index); //Just retrieves the item
//        }
        //} catch (IndexOutOfBoundsException e) {
        //    System.out.println("Is the list empty? T or F? " + list.isEmpty());
        //}
        //return null; // This wouldn't work without adding a null, I don't presume to understand why
//    }
    // My list is empty, so it can't access the index. Hm, how to fix.



    public void removeItem(int index, int qty) {
        Item item = getItem(index);
        if (item.getQuantity() >= 0) {//If the qty is greater than 0, then just decrease the qty
            item.decreaseQuantity(item.getQuantity());
        } else {
            list.remove(index);//If the quantity is less than 0, then it gets removed completely
        }
    }

    //The sort method uses the Collections sort on list.
    public void sort() {
        Collections.sort(list); //<---!!
        //Collections.sort(Item); wrong
    }

    //This is my blueprint that will get defined in ItemInventory
    public void addItem(Item item) {

    }
}

