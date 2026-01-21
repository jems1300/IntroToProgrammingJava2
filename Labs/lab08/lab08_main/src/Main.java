public class ItemDemo {
    public static void main(String[] args) {
        ItemInventory items = new ItemInventory();

        // adding new items to the list
        items.addItem(new Item("potion", 5));
        items.addItem(new Item("elixir", 2));
        items.addItem(new Item("staff", 1));

        // adding an existing item to the list
        items.addItem(new Item("potion", 3));

        // removing some of an item from the list
        items.removeItem(0, 1);

        // removing an item from the list
        items.removeItem(1, 1);

        // get each item from the inventory
        for (int index = 0; index < 2; index++)
            System.out.println(items.getItem(index));

		/*
			Expected output:
			This is a(n) potion. You have 8 of these.
			This is a(n) elixir. You have 1 of these.
		*/

        // sort the inventory
        items.sort();

        // get each item from the inventory again
        for (int index = 0; index < 2; index++)
            System.out.println(items.getItem(index));

		/*
			Expected output:
			This is a(n) elixir. You have 1 of these.
			This is a(n) potion. You have 8 of these.
		*/
    }
}