/* 
  🧬 What Is Inheritance?
Inheritance is a core concept of Object-Oriented Programming (OOP). 
It enables a class (called the subclass or child class) to inherit fields and methods from another class (called the superclass or parent class). 
This forms an is-a relationship.
It's implemented using the extends keyword.

Why Use Inheritance in Java?
Code Reusability
Method Overriding
Abstraction



Types : 

Single Inheritance
Multilevel Inheritance
Hierarchical Inheritance
Multiple Inheritance
Hybrid Inheritance

*/


/* Single Inheritance = 1P , 1C  */

// Parent class = superclass  = base class
class Animal {
    void sound() {
        System.out.println("Animal makes a sound");
    }
}

// Child class = subclass = derived class
class Dog extends   Animal {
    void dog() {
        System.out.println("Dog barks");
    }
}


// Main class
public class inheritance_01  {
    public static void main(String[] args) {
       Dog d = new Dog();
       d.sound();
       d.dog();   
    }
}


