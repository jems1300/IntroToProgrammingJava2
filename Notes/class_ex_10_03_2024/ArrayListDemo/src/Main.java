import java.util.ArrayList;  // This lets us use ArrayList, a special type of list.
import java.util.Arrays;     // This helps us use arrays and convert between them.
import java.util.Collections; // This has useful methods for working with collections (like lists).

// This is our main class where everything happens.
public class Main {
    public static void main(String[] args) {
        // Here we create a list called 'cities' that will hold city names.
        ArrayList<String> cities = new ArrayList<>();

        // We also create an empty list for numbers, though we won't use it here.
        ArrayList<Integer> numbers = new ArrayList<>();

        // We create an array with space for 3 city names.
        String[] citiesArray = new String[3];

        // We add a city name to our list. Lists are like boxes that can hold things, and we start with "San Antonio".
        cities.add("San Antonio");

        // We also put "San Antonio" in our array at position 0 (the first position).
        citiesArray[0] = "San Antonio";

        // Now we get the first city from our list and print it out.
        String city = cities.get(0);
        System.out.println(city); // This will print "San Antonio".

        // We do the same for the array and print it out.
        String cityFromArray = citiesArray[0];
        System.out.println(cityFromArray); // This will also print "San Antonio".

        // We change the first city in our list from "San Antonio" to "Houston".
        cities.set(0, "Houston");
        // We also change the first city in our array to "Houston".
        citiesArray[0] = "Houston";

        // Now we get the first city again and print it.
        city = cities.get(0);
        System.out.println(city); // This will print "Houston".

        // We remove the first city from our list, so now it's empty there.
        cities.remove(0);
        // We also set the first position in our array to null, which means it's empty.
        citiesArray[0] = null;

        // Next, we add two more cities to our list.
        cities.add("Austin");
        cities.add("Dallas");

        // We use a special loop to go through each city in our list and print them out.
        for (String cty : cities) {
            System.out.println(cty); // This will print "Austin" and "Dallas".
        }

        // We find out how many cities are in our list and print that number.
        int size = cities.size();
        System.out.println(size); // This will print 2 because we added Austin and Dallas.

        // Now we fill our array with three city names.
        citiesArray[0] = "San Antonio";
        citiesArray[1] = "College Station";
        citiesArray[2] = "Austin";

        // We create a new list called 'cities' from our array.
        // This combines the items in our array into a list.
        cities = new ArrayList<>(Arrays.asList(citiesArray));

        // We print a blank line for better spacing.
        System.out.println();

        // We print out all the cities in our new list.
        for (String cty : cities) {
            System.out.println(cty); // This will print each city in the list.
        }

        // We create a new array that will hold the same number of cities as our list.
        String[] moreCities = new String[cities.size()];
        // We copy the cities from the list into our new array.
        cities.toArray(moreCities);

        // We print a blank line again.
        System.out.println();

        // Now we print out all the cities in our new array.
        for (String cty : moreCities) {
            System.out.println(cty); // This will print each city from the array.
        }

        // We use Collections to find the smallest and largest city names in alphabetical order.
        System.out.println(Collections.min(cities)); // This will print the smallest city name.
        System.out.println(Collections.max(cities)); // This will print the largest city name.

        // We sort the cities in alphabetical order and print them.
        Collections.sort(cities);
        System.out.println(cities); // This shows the cities sorted.

        // Then we shuffle the cities, which mixes them up randomly.
        Collections.shuffle(cities);
        System.out.println(cities); // This shows the cities in random order.
    }
}