/* 
 🔹 What is Abstraction?

Abstraction in Java is the process of hiding internal details (how something works) and showing only the essential features (what it does).

It helps to reduce complexity and increase code security and flexibility.

👉 That’s abstraction — showing only what’s necessary.

🔹 Abstraction in Java (Definition)

Abstraction in Java is achieved by using 
abstract classes and 
interfaces.

🔹 1. Abstract Class

An abstract class is a way to achieve abstraction in Java. 
It is declared using the abstract keyword and can contain both abstract methods non abstract methods.

Syntax:
abstract class ClassName {
    abstract void methodName(); // abstract method (no body)

    void normalMethod() {
        // non-abstract (concrete) method
    }
}


🔹 4. Why Use Abstraction?

✅ Hide implementation details
✅ Improve security
✅ Reduce code complexity
✅ Achieve loose coupling
✅ Easier maintenance and flexibility

*/




// abstraction class java : 90 % abstraction achieve
// interface = 100 % 



public abstract class Animal {
    public abstract void talk();

    public void name() {
        System.out.println("Animal class");
    }
}










/* assignment : 

1.tv remote on / off - abstraction

Q2. Vehicle Information

Create an abstract class Vehicle with:

Abstract method void start()
Concrete method void stop() → prints "Vehicle stopped"


Q3. Shape Area Calculator

Create an abstract class Shape with:

Abstract method double area()
Concrete method void displayArea()



Q4. Employee Salary

Create an abstract class Employee with:

Fields: name, salary

Abstract method: void calculateSalary()
Concrete method: void showInfo()


⚙️ Part 2 – Interface Assignments
Q5. Bank Interface

Create an interface Bank with methods:

void deposit()
void withdraw()

Implement it in classes:

SBI
HDFC
*/