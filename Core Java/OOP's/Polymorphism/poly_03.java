class Shape {
    void draw() {
        System.out.println("Drawing shape");
    }
}

class Circle extends Shape {
    void draw() {
        System.out.println("Drawing circle");
    }
}

class Square extends Shape {
    void draw() {
        System.out.println("Drawing square");
    }
}

public class poly_03 {
    public static void main(String[] args) {
        Shape s;

        s = new Circle();
        s.draw();

        s = new Square();
        s.draw();
    }
}


/*
Create a class IBM 
and add method hiring()

then you will create hrmanager subclass from IBM, print their name , department and print st .(Hiring...)

then you will create SoftwareEng class from hrmanager, 
print Post , their name, and salary package

similar create Juniordep class from hrmanager
print Post , their name, and salary package


then print all data with salary package.
 */