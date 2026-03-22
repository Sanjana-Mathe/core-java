/*

Polymorphism means one name – many forms.

⭐ Types of Polymorphism in Java

Compile-time Polymorphism → Method Overloading

Runtime Polymorphism → Method Overriding 



⭐ Why Polymorphism is Important?
----------------------------------------------------

✔ Code becomes more flexible
✔ Allows method reuse
✔ Supports dynamic behavior
✔ Reduces code duplication
✔ Useful in OOP frameworks & real-world projects
*/


/* 
 1. Compile-Time Polymorphism (Method Overloading)

 Method Overloading:
Same method name → different parameters
(decision happens at compile time).
-- based on parameters
*/

class Calculator {
    int add(int a, int b) {
        return a + b;
    }

    int add(int a, int b, int c) {
        return a + b + c;
    }

    double add(double a, double b) {
        return a + b;
    }
}

public class poly_01 {
    public static void main(String[] args) {
        Calculator c = new Calculator();

        System.out.println(c.add(10, 20, 10));
    }
}



