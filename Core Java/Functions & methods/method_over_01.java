/*Method Overloading in Java Functions
✅ What is it?

Method Overloading allows you to create multiple methods (functions) 
with the same name in a class, but with different parameter lists.

    
🔁 What is Method Overloading?
Method Overloading is a feature in Java where multiple methods can have 
the same name but different parameter lists within the same class.

It's a form of compile-time polymorphism (also known as static polymorphism).
*/

public class method_over_01 {

    int add(int a, int b) {
        return a + b;
    }

    int add(int a, int b, int c) {
        return a + b + c;
    }

    public static void main(String[] args) {

        method_over_01 calc = new method_over_01();
        
        System.out.println(calc.add(10, 20));       
        System.out.println(calc.add(10, 20, 30));   
    }
}
