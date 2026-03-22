/* 
🔹 What is this keyword in Java?

The this keyword in Java is a reference variable that refers to the current object — the object whose method or constructor is being called.

So,

this = reference to the current instance of a class.


🧩 Why do we use this?
1️⃣ To differentiate between instance variables and local variables

If local (method/constructor) variables have the same name as instance variables, we use this to refer to the instance variable.
*/

public class Student {
    String name; // instance variable
    int age;

    // Constructor parameters have same names
    Student(String n, int a) {
        this.name = n;  // 'this.name' = instance variable
        this.age = a;    // 'age' = local variable
    }

    void show() {
        System.out.println("Name: " + this.name);
        System.out.println("Age: " + this.age);
    }

    public static void main(String[] args) {
        Student s1 = new Student("Omkar", 21);
        s1.show();
    }
}
