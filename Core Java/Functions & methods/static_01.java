/*
Static Method :
Belongs to the class, can be called without creating an object. 

*/

public class static_01 {
    static void show() {
        System.out.println("Static Method");
    }

  

    public void good(){
        System.out.println("Gooooood...");
    }

    public static void main(String[] args) {
        show();

        static_01 xyz = new static_01();
        xyz.good();   
    }
}
