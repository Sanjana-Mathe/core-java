/* Hierarchical Inheritance = 1B , then all derived class */

// base class
class Vehicle {
    Vehicle() {
        System.out.println("This is a Vehicle");
    }
}

// child class
class Car extends Vehicle {
    Car() {
        System.out.println("This Vehicle is Car");
    }
}

// child class
class Bus extends Vehicle {
    Bus() {
        System.out.println("This Vehicle is Bus");
    }
}

public class inheritance_03 {
    public static void main(String[] args) {
        Car obj1 = new Car(); 
        Bus obj2 = new Bus(); 
    }
}

