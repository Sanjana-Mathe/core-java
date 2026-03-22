// copy constructor

class Car {
    String model;
    int year;

    // Parameterized constructor
    Car(String m, int y) {
        model = m;
        year = y;
    }

    // Copy constructor
    Car(Car otherCar) {
        model = otherCar.model;
        year = otherCar.year;
    }

    void display() {
        System.out.println("Model: " + model + ", Year: " + year);
    }
}

public class const_03 {
    public static void main(String[] args) {
        Car car1 = new Car("Tesla", 2023);
        Car car2 = new Car(car1);  // Copy constructor called

        car1.display();
        car2.display();
    }
}
