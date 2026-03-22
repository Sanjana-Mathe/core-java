import java.util.HashSet;

public class hashset_02 {
    public static void main(String[] args) {

        //  Create HashSet
        HashSet<String> set = new HashSet<>();

        //  add()
        set.add("Java");
        set.add("Python");
        set.add("C++");
        set.add("Java");   
        set.add(null);     

        System.out.println("After add(): " + set);

       


        //iterator()
        // System.out.println("Using Iterator:");
        
        // Iterator<String> itr = set.iterator();
        // while (itr.hasNext()) {
        //     System.out.println(itr.next());
        // }




        //  forEach() (Java 8)
        System.out.println("Using forEach:");

        // set.forEach(System.out::println);

        // :: = scope resolution
        
        for (String s : set){
            System.out.println(" "+s);
        }



        //  addAll()
        HashSet<String> set2 = new HashSet<>();
        set2.add("Spring");
        set2.add("Hibernate");


        set.addAll(set2);
        System.out.println("After addAll(): " + set);




        // retainAll()
        HashSet<String> set3 = new HashSet<>();
        set3.add("Java");
        set3.add("Spring");

        set.retainAll(set3);
        System.out.println("After retainAll(): " + set);



        //  removeAll()
        set.removeAll(set3);
        System.out.println("After removeAll(): " + set);


        
        //  clear()
        set.clear();
        System.out.println("After clear(): " + set);

    }
}
