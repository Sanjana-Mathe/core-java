import java.util.TreeSet;
import java.util.Comparator;

public class TreeSetComparator {
    public static void main(String[] args) {

        TreeSet<Integer> set = new TreeSet<>(Comparator.reverseOrder());

        set.add(10);
        set.add(30);
        set.add(20);

        System.out.println(set);
    }
}
