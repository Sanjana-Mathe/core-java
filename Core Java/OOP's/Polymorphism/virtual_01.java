class Animal {
    void sound() {   // virtual method
        System.out.println("Animal makes a sound");
    }
}

class Dog extends Animal {
    @Override
    void sound() {
        System.out.println("Dog barks");
    }
}

class Cat extends Animal{
    @Override
    void sound() {
        System.out.println("Cat Meows...");
    }
}

public class virtual_01 {
    public static void main(String[] args) {

        Animal a = new Dog(); 
        a.sound();            // runtime decision


        // Animal a = new Animal();
        // a.sound();
    }
}
