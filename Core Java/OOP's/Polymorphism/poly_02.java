/*
✅ 2. Runtime Polymorphism (Method Overriding)
----------------------------------------------------

Method Overriding:
Same method → same parameters → different class
(decision happens at runtime).
-- based on objects

*/

class Animal {
    void sound() {
        System.out.println("Animal makes sound");
    }
}

class Dog extends Animal {
    void sound() {
        System.out.println("Dog barks");
    }
}

class Cat extends Animal {
    void sound() {
        System.out.println("Cat meows");
    }
}

public class poly_02 {
    public static void main(String[] args) {
        Animal d;

        d = new Cat();
        d.sound();

        d = new Dog();
        d.sound();

        d = new Animal();
        d.sound();

    }
}

