public class Main {
    public static void main(String[] args) {
        Stack stack = new Stack();
        stack.push("hello");
        stack.push(10);
        stack.push(true);

        while (!stack.isEmpty()) {
            System.out.println(stack.pop());
        }

        System.out.println(stack.pop());
    }
}