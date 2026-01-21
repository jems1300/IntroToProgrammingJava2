import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<String> item = new ArrayList<>();

        item.add("Elixir of Invulnerability");
        item.add("Potion of Heartburn");
        item.add("Cantry Book Spell");

        //Imagine this replaces the first value
        item.set(0, "Sushi");

        //This removes the item
        item.remove(2);

        //This just clears everything
        item.clear();

        //This displays EVERYTHING within our list
        for(int i=0; i<item.size();i++) {
            System.out.println(item.get(i));
        }

    }
}