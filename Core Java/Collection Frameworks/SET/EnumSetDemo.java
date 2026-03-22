import java.util.EnumSet;

public class EnumSetDemo {

    // Step 1: Create enum
    enum Day {
        MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY, SUNDAY
    }

    public static void main(String[] args) {

        // 1. allOf()
        EnumSet<Day> allDays = EnumSet.allOf(Day.class);
        System.out.println("allOf(): " + allDays);



        // 2. noneOf()
        EnumSet<Day> noDays = EnumSet.noneOf(Day.class);
        System.out.println("noneOf(): " + noDays);



        // 3. of()
        EnumSet<Day> weekend = EnumSet.of(Day.SATURDAY, Day.SUNDAY);
        System.out.println("of(): " + weekend);



        // 4. range()
        EnumSet<Day> workingDays = EnumSet.range(Day.MONDAY, Day.FRIDAY);
        System.out.println("range(): " + workingDays);



        // 5. add()
        workingDays.add(Day.SATURDAY);
        System.out.println("after add(): " + workingDays);



        // 6. remove()
        workingDays.remove(Day.SATURDAY);
        System.out.println("after remove(): " + workingDays);



        // 7. contains()
        System.out.println("contains MONDAY? " + workingDays.contains(Day.MONDAY));


        // 8. size()
        System.out.println("size(): " + workingDays.size());


        // 9. isEmpty()
        System.out.println("isEmpty(): " + noDays.isEmpty());


        // 10. clear()
        weekend.clear();
        System.out.println("after clear(): " + weekend);


    
        // 11. iteration
        System.out.println("Iterating workingDays:");
        for (Day d : workingDays) {
            System.out.println(d);
        }
    }
}
