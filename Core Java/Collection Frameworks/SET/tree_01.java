import java.util.TreeSet;

public class tree_01 {
    public static void main(String[] args) {

        TreeSet<Integer> set = new TreeSet<>();

        // add()
        set.add(40);
        set.add(10);
        set.add(30);
        set.add(20);
        set.add(10);   // duplicate

        System.out.println("After add(): " + set);

        // size()
        System.out.println("Size: " + set.size());

        // contains()
        System.out.println("Contains 20? " + set.contains(20));

        // remove()
        set.remove(30);
        System.out.println("After remove(): " + set);




        
        // first() & last()
        System.out.println("First: " + set.first());
        System.out.println("Last: " + set.last());




        // higher() & lower()
        System.out.println("Higher than : " + set.higher(10));
        System.out.println("Lower than : " + set.lower(20));



        // ceiling() & floor()
        System.out.println("Ceiling of : " + set.ceiling(33));
        System.out.println("Floor of : " + set.floor(25));

        

        // descendingSet()
        System.out.println("Descending order: " + set.descendingSet());



        // pollFirst() & pollLast()
        System.out.println("Poll First: " + set.pollFirst());
        System.out.println("Poll Last: " + set.pollLast());


        System.out.println("After poll operations: " + set);



        // clear()
        set.clear();
        System.out.println("After clear(): " + set);

        // isEmpty()
        System.out.println("Is Empty? " + set.isEmpty());
    }
}
