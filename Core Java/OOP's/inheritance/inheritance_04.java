/*  Multiple inheritance : Through Interfaces*/

interface Father{
    void land();
}

interface Mother {
    void water();
}

// Subclass implementing both interfaces
class Child implements Father, Mother {
    Child() {
        System.out.println("This is an Child class");
    }

    public void land() {
        System.out.println("This is a Father class");
    }

    public void water() {
        System.out.println("This is a Mother class");
    }

}


public class inheritance_04 {
    public static void main(String[] args) {
        Child obj = new Child();
        obj.water();
        obj.land();
    }
}