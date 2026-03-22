import java.util.HashMap;

public class HashMapDemo {

    public static void main(String[] args) {

        // Create HashMap
        HashMap<Integer, String> map = new HashMap<>();

        // 1. put()
        map.put(101, "Java");
        map.put(102, "Python");
        map.put(103, "C++");
        map.put(104, "Java");   // duplicate value allowed
        map.put(null, "HTML");  // one null key allowed
        map.put(105, null);     // null value allowed

        System.out.println("Initial HashMap: " + map);

        // 2. get()
        System.out.println("get(102): " + map.get(102));


        // 3. containsKey()
        System.out.println("containsKey(103): " + map.containsKey(103));



        // 4. containsValue()
        System.out.println("containsValue(Java): " + map.containsValue("Java"));


        // 5. remove()
        map.remove(103);
        System.out.println("after remove(): " + map);


        // 6. size()
        System.out.println("size(): " + map.size());



        // 7. isEmpty()
        System.out.println("isEmpty(): " + map.isEmpty());


        // 8. keySet()
        System.out.println("keySet(): " + map.keySet());




        // 9. values()
        System.out.println("values(): " + map.values());


        // 10. entrySet()
        System.out.println("entrySet(): " + map.entrySet());


        // 11. Iterating HashMap
        System.out.println("Iterating using entrySet:");

        for (HashMap.Entry<Integer, String> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " = " + entry.getValue());
        }




        // 12. replace()
        map.replace(102, "JavaScript");
        System.out.println("after replace(): " + map);




        // 13. putIfAbsent()
        map.putIfAbsent(106, "Go");
        System.out.println("after putIfAbsent(): " + map);


        
        // 14. clear()
        map.clear();
        System.out.println("after clear(): " + map);
    }
}
