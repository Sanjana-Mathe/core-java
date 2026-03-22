/* 2️⃣ To call another constructor in the same class

We can use this() to invoke another constructor from a constructor (also known as constructor chaining). */

public class Student_01 {
    String name;
    int age;

    Student_01() {
        this("Unknown", 18); // calls parameterized constructor
    }

    Student_01(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void display() {
        System.out.println(name + " - " + age);
    }

    public static void main(String[] args) {
        Student_01 s1 = new Student_01();
        s1.display();

        Student_01 s2 = new Student_01("Omkar", 21);
        s2.display();
    }
}
