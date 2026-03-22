import java.util.LinkedList;

public class linkedlist_01 {
    public static void main(String[] args) {

        // 1. Create LinkedList
        LinkedList<String> list = new LinkedList<>();

        // 2. add() method
        list.add("Java");
        list.add("Python");
        list.add("C++");
        list.add("Java");   // duplicate allowed
        list.add(null);     // null allowed

        System.out.println("After add(): " + list);

        // 3. addFirst()
        list.addFirst("Spring");
        System.out.println("After addFirst(): " + list);

        // // 4. addLast()
        list.addLast("Hibernate");
        System.out.println("After addLast(): " + list);



        // 5. get()
        System.out.println("Element at index 2: " + list.get(2));

        // 6. getFirst() & getLast()
        System.out.println("First element: " + list.getFirst());
        System.out.println("Last element: " + list.getLast());


        // 7. set()
        list.set(3, "Django");
        System.out.println("After set(): " + list);


        // 8. remove()
        list.remove();   // removes first element
        System.out.println("After remove(): " + list);


        // 9. removeFirst()
        list.removeFirst();
        System.out.println("After removeFirst(): " + list);

        // 10. removeLast()
        list.removeLast();
        System.out.println("After removeLast(): " + list);

        // 11. remove(object)
        list.remove("Java");
        System.out.println("After remove(object): " + list);

        // 12. size()
        System.out.println("Size of list: " + list.size());

        // 13. contains()
        System.out.println("Contains Python? " + list.contains("Python"));

        // 14. Iteration
        System.out.println("Iterating elements:");
        for (String s : list) {
            System.out.println(s);
        }

        // 15. clear()
        list.clear();
        System.out.println("After clear(): " + list);
    }
}
