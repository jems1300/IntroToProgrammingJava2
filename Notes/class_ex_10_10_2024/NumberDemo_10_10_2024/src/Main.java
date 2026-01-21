import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Number> numberList = new ArrayList<>();
        numberList.add(new Integer(42));
        numberList.add(new Double(127.5));
        numberList.add(new Float(39.5));
        numberList.add(new Byte((byte)63));

        //Find a way to explain this on your own terms 
        double smallest = numberList.get(0).doubleValue();
        for (int index = 1; index < numberList.size(); index++) {
            if (numberList.get(index).doubleValue() < smallest) {
                smallest = numberList.get(index).doubleValue();
            }
        }
        //This will be able to compare elements using doubleValue
        System.out.println(smallest);
    }
}