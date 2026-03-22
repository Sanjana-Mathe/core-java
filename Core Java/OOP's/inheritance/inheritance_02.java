/* Multilevel Inheritance = 1B, 1IB , 1C  */


// base class 1
class GrandParent {
    GrandParent() {
        System.out.println("This is a GrandParent class");
    }
}

// intermediate base class
class Parent extends GrandParent{
    Parent() {
        System.out.println("This is a Parent class");
    }
}

// child class
class Child extends Parent {
    Child() {
        System.out.println("This is a child class");
    }
}


public class inheritance_02 {
    public static void main(String[] args) {
        Child obj = new Child(); 
    }
}