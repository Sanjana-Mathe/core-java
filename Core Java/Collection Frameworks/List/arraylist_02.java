import java.util.ArrayList;

public class arraylist_02 {
    public static void main(String[] args) {

       
        ArrayList<String> list = new ArrayList<>();

        //  add() method
        list.add("Java");
        list.add("Python");
        list.add("C++");
        list.add("Java");   // duplicate allowed
        list.add(null);     // null allowed

        System.out.println("After add(): " + list);


        // add(index, element)
        list.add(1, "Spring");
        System.out.println("After add(index, element): " + list);



        //get()
        System.out.println("Element at index 2: " + list.get(2));

        
        //set()
        list.set(3, "MYSQL");
        System.out.println("After set(): " + list);



        // // remove(index)
        list.remove(4);
        System.out.println("After remove(index): " + list);



        //remove(object)
        list.remove("Java");   // removes first occurrence
        System.out.println("After remove(object): " + list);



        // size()
        System.out.println("Size of list: " + list.size());



        // contains()
        System.out.println("Contains Python? " + list.contains("Python"));



        // isEmpty()
        System.out.println("Is list empty? " + list.isEmpty());



        // Iteration using for-each (datatypes)

        System.out.println("Iterating elements:");
        for (String s : list) {
            System.out.println(s);
        }



        // clear()
        list.clear();
        System.out.println("After clear(): " + list);
    }
}
