//  parameterized constructor
class Car {
    String model;
    int year;

    // Parameterized constructor
    Car(String m, int y) {
        model = m;
        year = y;
    }

   
    void display() {
        System.out.println("Model: " + model + ", Year: " + year);
    }
}

public class const_02 {
    public static void main(String[] args) {
        
        Car car1 = new Car("Toyota", 2020);
        
        car1.display();

        Car c2 = new Car("XUV", 2026);
        c2.display();
    }
}
