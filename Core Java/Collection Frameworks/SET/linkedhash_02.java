import java.util.LinkedHashSet;

public class linkedhash_02 {
    public static void main(String[] args) {

        LinkedHashSet<String> set = new LinkedHashSet<>();

        // add()
        set.add("Java");
        set.add("Python");
        set.add("C++");
        set.add("Java");   // duplicate
        set.add(null);     // one null allowed

        System.out.println("After add(): " + set);


        // iterator()
        // System.out.println("Using Iterator:");
        // Iterator<String> itr = set.iterator();
        // while (itr.hasNext()) {
        //     System.out.println(itr.next());
        // }
        

        // forEach()
        System.out.println("Using forEach:");
        for(String i : set){
            System.out.println(i);
        }



        // addAll()
        LinkedHashSet<String> set2 = new LinkedHashSet<>();
        set2.add("Spring");
        set2.add("Hibernate");

        set.addAll(set2);
        System.out.println("After addAll(): " + set);



        // retainAll()
        LinkedHashSet<String> set3 = new LinkedHashSet<>();
        set3.add("Java");
        set3.add("Spring");

        set.retainAll(set3);
        System.out.println("After retainAll(): " + set);

        // removeAll()
        set.removeAll(set3);
        System.out.println("After removeAll(): " + set);


        
        // clear()
        set.clear();
        System.out.println("After clear(): " + set);

        
    }
}
