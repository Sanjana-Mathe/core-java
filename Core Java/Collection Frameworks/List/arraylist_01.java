import java.util.ArrayList;
import java.util.List;

public class arraylist_01 {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>();

        list.add("Java");
        list.add("Python");
        list.add("Java");   // Duplicate allowed
        list.add(null);     // Null allowed

        System.out.println(list);
        System.out.println(list.get(1));
    }
}
