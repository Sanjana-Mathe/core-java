import java.util.Stack;

public class StackDemo {
    public static void main(String[] args) {

        // 1. Create Stack
        Stack<Integer> stack = new Stack<>();

        // 2. push()
        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);

        System.out.println("After push(): " + stack);

        // 3. peek()
        System.out.println("Top element (peek): " + stack.peek());

        // 4. pop()
        System.out.println("Removed element (pop): " + stack.pop());
        System.out.println("After pop(): " + stack);

        // 5. search()
        System.out.println("Position of 20: " + stack.search(20));

        // 6. empty()
        System.out.println("Is stack empty? " + stack.empty());

        
    }
}
