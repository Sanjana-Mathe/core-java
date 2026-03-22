/*
How to Achieve Similar Behavior in Java?

Java uses methods instead of operator overloading.
*/

class Complex {
    int real, imag;

    Complex(int r, int i) {
        real = r;
        imag = i;
    }

    Complex add(Complex c) {
        return new Complex(real + c.real, imag + c.imag);
    }

    void display() {
        System.out.println(real + " + " + imag + "i");
    }
}

public class op_01 {
    public static void main(String[] args) {

        Complex c1 = new Complex(2, 3);
        Complex c2 = new Complex(4, 5);

        Complex c3 = c1.add(c2);   // method instead of +
        c3.display();
    }
}
