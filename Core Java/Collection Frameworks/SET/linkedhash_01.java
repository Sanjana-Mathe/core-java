import java.util.LinkedHashSet;

public class linkedhash_01 {
    public static void main(String[] args) {

        LinkedHashSet<String> set = new LinkedHashSet<>();

        // add()
        set.add("Java");
        set.add("Python");
        set.add("C++");
        set.add("Java");   // duplicate
        set.add(null);     // one null allowed

        System.out.println("After add(): " + set);


        
        // size()
        System.out.println("Size: " + set.size());


        // contains()
        System.out.println("Contains Java? " + set.contains("Java"));


        // remove()
        set.remove("C++");
        System.out.println("After remove(): " + set);



      

        // clear()
        set.clear();
        System.out.println("After clear(): " + set);

        
    }
}
