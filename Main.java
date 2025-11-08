

public class Main {
    public static void main(String[] args) {
        ArrayStack stack = new ArrayStack(3);

        stack.push("Apple");
        stack.push("Banana");
        stack.push("watermellon");
        stack.push("Date");

        System.out.println("Top element: " + stack.peek());
        System.out.println("Stack size: " + stack.size());

        stack.display();

        stack.pop();
        stack.pop();

        System.out.println("After popping:");
        stack.display();
    }
}