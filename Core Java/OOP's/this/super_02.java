// Call Parent Class Method


class Parent {
    void display() {
        System.out.println("Parent display method");
    }
}

class Child extends Parent {
    void display() {
        System.out.println("Child display method");
        super.display(); // call parent method
    }
}

public class super_02 {
    public static void main(String[] args) {
        Child c = new Child();
        c.display();
    }
}
