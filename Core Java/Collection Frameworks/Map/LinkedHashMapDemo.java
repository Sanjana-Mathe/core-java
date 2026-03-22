import java.util.LinkedHashMap;

public class LinkedHashMapDemo {

    public static void main(String[] args) {

        // Create LinkedHashMap
        LinkedHashMap<Integer, String> map = new LinkedHashMap<>();

        // 1. put()
        map.put(1, "Java");
        map.put(2, "Python");
        map.put(3, "C++");
        map.put(4, "Java");     // duplicate value allowed
        map.put(null, "HTML");  // one null key allowed
        map.put(5, null);       // null value allowed

        System.out.println("Initial LinkedHashMap: " + map);

        // 2. get()
        System.out.println("get(2): " + map.get(2));


        // 3. containsKey()
        System.out.println("containsKey(3): " + map.containsKey(3));


        // 4. containsValue()
        System.out.println("containsValue(Java): " + map.containsValue("Java"));


        // 5. remove()
        map.remove(3);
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


        // 11. Iterating LinkedHashMap
        System.out.println("Iterating using entrySet:");
        for (Map.Entry<Integer, String> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " = " + entry.getValue());
        }


        // 12. replace()
        map.replace(2, "JavaScript");
        System.out.println("after replace(): " + map);


        // 13. putIfAbsent()
        map.putIfAbsent(6, "Go");
        System.out.println("after putIfAbsent(): " + map);

        
        // 14. clear()
        map.clear();
        System.out.println("after clear(): " + map);
    }
}
