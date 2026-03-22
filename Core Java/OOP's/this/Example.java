/* 5️⃣ To access current class methods or constructors

You can use this to explicitly call current class methods if needed: */

public class Example {
    void greet() {
        System.out.println("Hello!");
    }

    void callGreet() {
        this.greet(); // same as greet();
    }

    public static void main(String[] args) {
        Example e = new Example();
        e.callGreet();
    }
}
