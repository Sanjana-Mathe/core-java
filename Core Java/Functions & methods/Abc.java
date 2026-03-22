/*
🔹 What is a Function (Method) in Java?

In Java, a function is called a method. 
It is a block of code that performs a specific task and is executed when it is called.


🔸 Syntax of a Method in Java : 
        returnType methodName(parameterList) 
        {
            // method body  }

            
🔹 Why Use Functions?
Code reusability
Modularity
Easy to test/debug
Improves readability




🔸 Types of Methods in Java
1. Predefined Methods :()
These are built-in methods provided by Java libraries.


2. User-defined Methods :
These are methods that you create to perform specific tasks.

void = null / empty

*/




// Creating a method
public class Abc
{
    public void printMessage() {
        System.out.println("Hello, World !");
    }

    public static void main(String[] args) {
        // Create an instance of the Method class
        Abc obj = new Abc();

        
        
        // Calling the method
        obj.printMessage();
         
    }   
}