import java.util.HashSet;

public class hashset_01 {
    public static void main(String[] args) {

        //  Create HashSet
        HashSet<String> set = new HashSet<>();

        //  add()
        set.add("Java");
        set.add("Python");
        set.add("C++");
        set.add("Java");   // duplicate
        set.add(null);     // only one null allowed

        System.out.println("After add(): " + set);

        // size()
        System.out.println("Size: " + set.size());



        // contains()
        System.out.println("Contains Java? " + set.contains("Java"));
        System.out.println("Contains Ruby? " + set.contains("Ruby"));



        //  remove()
        set.remove("C++");
        System.out.println("After remove(): " + set);


        
        // isEmpty()
        System.out.println("Is Empty? " + set.isEmpty());

        
    }
}
