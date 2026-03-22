import java.util.Map;
import java.util.TreeMap;

public class TreeMapDemo {

    public static void main(String[] args) {

        // Create TreeMap
        TreeMap<Integer, String> map = new TreeMap<>();

        // 1. put()
        map.put(103, "Java");
        map.put(101, "Python");
        map.put(104, "C++");
        map.put(102, "Java");   // duplicate value allowed
        map.put(105, null);     // null value allowed

        System.out.println("Initial TreeMap: " + map);

        
        // 2. get()
        System.out.println("get(102): " + map.get(102));


        // 3. containsKey()
        System.out.println("containsKey(101): " + map.containsKey(101));


        // 4. containsValue()
        System.out.println("containsValue(Java): " + map.containsValue("Java"));


        // 5. remove()
        map.remove(104);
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


        // 11. Iterating TreeMap
        System.out.println("Iterating using entrySet:");
        for (Map.Entry<Integer, String> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " = " + entry.getValue());
        }


        // 12. firstKey() and lastKey()
        System.out.println("firstKey(): " + map.firstKey());
        System.out.println("lastKey(): " + map.lastKey());


        // 13. headMap(), tailMap(), subMap()
        System.out.println("headMap(103): " + map.headMap(103));
        System.out.println("tailMap(102): " + map.tailMap(102));
        System.out.println("subMap(101, 104): " + map.subMap(101, 104));


        // 14. clear()
        map.clear();
        System.out.println("after clear(): " + map);
    }
}
