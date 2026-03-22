/*
 Non-Static Method :
Requires an object to be called.

parameters = arguments
1. Formal
2. Actual

*/

public class nonstatic {
    // Non-static method
    public void greet(String name) {       // Fromal
        System.out.println("Hello, " + name + "!");
    }
    
    public static void main(String[] args) 
    {
        // Create object to call non-static method
        nonstatic obj = new nonstatic();
        obj.greet("John");      // Actual
        obj.greet("Aditya"); 
    }
}
