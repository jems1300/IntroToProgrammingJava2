import java.util.ArrayList;
public class Stack {
    private ArrayList<Object> list;

    //Initialize a list without any objects inside it
    public Stack() {
        list = new ArrayList<>();
    }

    public void push(Object elem) {
        list.add(elem);
    }

    public Object pop() {
        if (isEmpty()) {
            return null;
        }

        return list.remove(list.size() - 1);
    }

    public Object peek() {
        if (isEmpty()) {
            return null;
        }
        return list.get(list.size() - 1);
    }

    public int getSize() {
        return list.size();
    }

    public boolean isEmpty() {
        return list.isEmpty();
    }

}
