public class ArrayStack {
    private String[] stackArray;
    private int top;


    public ArrayStack(int size) {
        stackArray = new String[size];
        top = -1;
    }

    public void push(String value) {
        if (top == stackArray.length - 1) {
            expand(); // expand when full
        }
        stackArray[++top] = value;
        System.out.println(value + " pushed into stack.");
    }


    public String pop() {
        if (isEmpty()) {
            System.out.println("Stack is empty. Nothing to pop.");
            return null;
        }
        String value = stackArray[top--];
        System.out.println(value + " popped from stack.");
        return value;
    }

    public String peek() {
        if (isEmpty()) {
            System.out.println("Stack is empty.");
            return null;
        }
        return stackArray[top];
    }

    public boolean isEmpty() {
        return top == -1;
    }

    public int size() {
        return top + 1;
    }

    public void display() {
        if (isEmpty()) {
            System.out.println("Stack is empty.");
            return;
        }
        System.out.println("Stack elements:");
        for (int i = top; i >= 0; i--) {
            System.out.println(stackArray[i]);
        }
    }

    private void expand() {
        String[] newArray = new String[stackArray.length * 2];
        for (int i = 0; i < stackArray.length; i++) {
            newArray[i] = stackArray[i];
        }
        stackArray = newArray;
        System.out.println("Stack expanded to size " + stackArray.length);
    }
}