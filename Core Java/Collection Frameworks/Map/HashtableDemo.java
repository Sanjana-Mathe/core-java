import java.util.Hashtable;
import java.util.Map;

public class HashtableDemo {

    public static void main(String[] args) {

        // Create Hashtable
        Hashtable<Integer, String> table = new Hashtable<>();

        // 1. put()
        table.put(1, "Java");
        table.put(2, "Python");
        table.put(3, "C++");
        table.put(4, "Java");   // duplicate value allowed

        // table.put(null, "HTML"); // ❌ NullPointerException
        // table.put(5, null);      // ❌ NullPointerException

        System.out.println("Initial Hashtable: " + table);


        // 2. get()
        System.out.println("get(2): " + table.get(2));


        // 3. containsKey()
        System.out.println("containsKey(3): " + table.containsKey(3));


        // 4. containsValue()
        System.out.println("containsValue(Java): " + table.containsValue("Java"));


        // 5. remove()
        table.remove(3);
        System.out.println("after remove(): " + table);


        // 6. size()
        System.out.println("size(): " + table.size());


        // 7. isEmpty()
        System.out.println("isEmpty(): " + table.isEmpty());


        // 8. keySet()
        System.out.println("keySet(): " + table.keySet());


        // 9. values()
        System.out.println("values(): " + table.values());


        // 10. entrySet()
        System.out.println("entrySet(): " + table.entrySet());


        // 11. Iterating Hashtable
        System.out.println("Iterating using entrySet:");
        for (Map.Entry<Integer, String> entry : table.entrySet()) {
            System.out.println(entry.getKey() + " = " + entry.getValue());
        }


        // 12. replace()
        table.replace(2, "JavaScript");
        System.out.println("after replace(): " + table);

        
        // 13. clear()
        table.clear();
        System.out.println("after clear(): " + table);
    }
}
