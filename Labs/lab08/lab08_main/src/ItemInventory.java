public class ItemInventory extends Inventory { //< A subclass of Inventory, both ItemInventory
    //and inventory interface will use Item

    public ItemInventory() {
        //This is my constructor, and it will assign a new arraylist of items to
        //the list field

    }

    public void addItem(Item item) {
        //This method will search the list to see if the item being added is unique
        //If it's not unique and shares the same name, just increase the quantity

    }
}
