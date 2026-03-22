/*
 super Keyword in Java
What is super?

super is used to refer to the immediate parent class object.


Uses of super Keyword

| Use              | Purpose                       |
| ---------------- | ----------------------------- |
| `super.variable` | Access parent class variable  |
| `super.method()` | Call parent class method      |
| `super()`        | Call parent class constructor |

*/


// Access Parent Class Variable

class Parent {
    int x = 10;
}

class Child extends Parent {
    int x = 20;

    void show() {
        System.out.println(super.x); // parent variable
        System.out.println(this.x);  // child variable
    }
}

public class super_01{
    public static void main(String[] args) {
        Child c = new Child();
        c.show();
    }
}
