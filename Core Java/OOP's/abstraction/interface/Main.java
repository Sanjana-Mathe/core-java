/* 
Interface : 

Interfaces is a blueprint of a class used to achieve 100% abstraction in Java. It can contain abstract methods and constants but no method bodies (except default and static methods from Java 8 onward).

Implementation: To implement an interface we use the keyword “implements” with class.

Syntax:
interface InterfaceName {
    void methodName();  // abstract by default
}
*/

// abstract class
interface Vehicle{
    void model();
}


class Car1 implements Vehicle{
    public void model(){
        System.out.println("BMW car...");
    }
}

class Car2 implements Vehicle{
    public void model(){
        System.out.println("Defender car...");
    }
}


public class Main {
    public static void main(String[] args)
    {
        // Car1 x = new Car1();
        // x.model();

        // Car2 z = new Car2();
        // z.model();

        mangodetails s = new mangodetails();
        s.bill();
      
       
    }
}