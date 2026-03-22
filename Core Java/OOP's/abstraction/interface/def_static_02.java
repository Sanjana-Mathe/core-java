// default & static keywords - interface
/* 
default - Normal method
static - class through access
 */

interface Demo {

    void data(); 
    
    default void display(){
        System.out.println("Hii Python");
    }

    static void show(){
        System.out.println("Heyy Disha...");
    }

}

class Myclass implements Demo{
    public void data(){
        System.out.println("Hello Java");
    }
}

public class def_static_02 {
    public static void main(String[] args) {
        Myclass s = new Myclass();

        s.data();
        s.display();

       Demo.show();
    }
}
