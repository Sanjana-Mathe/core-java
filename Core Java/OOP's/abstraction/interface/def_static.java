interface Calculator {

    // abstract method
    void add(int a, int b);


    // default method
    default void sub(int a, int b) {
        System.out.println("Subtraction = " + (a - b));
    }


    // static method
    static void mul(int a, int b) {
        System.out.println("Multiplication = " + (a * b));
    }
}


class MyCalc implements Calculator {

    // implementing abstract method
    public void add(int a, int b) {
        System.out.println("Addition = " + (a + b));
    }
}


public class def_static {
    public static void main(String[] args) {

        MyCalc c = new MyCalc();

        c.add(10, 5);     // abstract method
        c.sub(10, 5);     // default method

        Calculator.mul(10, 5); // static method (called using interface name)
    }
}
