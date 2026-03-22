/* 
🔹 What is a String in Java?

In Java, a String is an object that represents a sequence of characters. 
It is part of the java.lang package and is immutable, meaning once a String object is created, its value cannot be changed.



🔹 How to Create Strings

There are two ways to create a String in Java:

1. String literal (Static Memory)
To make Java more memory efficient (because no new objects are created 
if it exists already in the string constant pool). 

Example:
String str = “GeeksforGeeks”; 




2. Using new keyword (Heap Memory)
In such a case, JVM will create a new string object in normal (non-pool) 
heap memory and the literal "Welcome" will be placed in the string constant pool. 
The variable s will refer to the object in the heap (non-pool)

Example :
String s = new String("Welcome");

Even if the same string exists, a new object is created.





🔹 Mutable Strings: StringBuilder and StringBuffer :

If you need to modify strings frequently, use:
➤ StringBuilder (Not thread-safe, faster)
➤ StringBuffer (Thread-safe, slower)


*/


public class string_01{
    public static void main(String[] args) {

        String s = "Java Programming";
        System.out.println(s);


        String s1 = new String("Java String");

        System.out.println(s1);

       
    } 
}