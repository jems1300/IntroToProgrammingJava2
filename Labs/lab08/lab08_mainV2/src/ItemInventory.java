import java.util.ArrayList;

//ItemInventory is a subclass of Inventory
public class ItemInventory extends Inventory{

    //Constructor
    public ItemInventory() {
        list = new ArrayList<Item>();
    }
    //Assigns a new ArrayList of items to the list field


    //This is the abstract method
    //This needs revision as well

    //I'm not sure on how to compare two names from the same object

    public void addItem(Item item, int qty) {
        if (item.equals(item.getName())) {
            item.increaseQuantity(qty);
        }
        else {
            list.add(item);
        }
    }
    //If the item has a *unique* name, add it to the list
    //If it shares an identical name, increase the quantity of the same item instead
}
