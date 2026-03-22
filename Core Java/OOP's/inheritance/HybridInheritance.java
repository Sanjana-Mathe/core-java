// Interface A
interface A {
    void show();
}

// Interface B extends A
interface B extends A {
    void msg();
}

// Interface C extends A
interface C extends A {
    void display();
}

// Class D implements B and C (Hybrid Inheritance)
class D implements B, C {

    public void show() {
        System.out.println("Show method from A");
    }

    public void msg() {
        System.out.println("Msg method from B");
    }

    public void display() {
        System.out.println("Display method from C");
    }
}

public class HybridInheritance {
    public static void main(String[] args) {
        D obj = new D();
        obj.show();
        obj.msg();
        obj.display();
    }
}
